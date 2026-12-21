import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.math.ceil
import kotlin.math.sqrt

val modules = providers.gradleProperty("modules").orElse("100")
val repeats = providers.gradleProperty("repeats").orElse("3")
val smoke = providers.gradleProperty("smoke").isPresent
val cli = file("../../cli/projectGenerator")
val output = file("../../projects_generated/benchmark-" + System.currentTimeMillis())

tasks.register("benchmark") {
    doLast {
        val size = modules.get().toInt()
        val rounds = repeats.get().toInt()
        require(size in 10..1000 && rounds in 1..30)
        require(JavaVersion.current() == JavaVersion.VERSION_21)
        check(output.mkdirs())
        println("Benchmark output: $output")
        val samples = output.resolve("samples.tsv")
        samples.writeText("round\tformat\tscenario\twall_ms\tpeak_tree_rss_kib\tconfiguration_duration\ttests\tcache\tstatus\n")
        val times = mutableMapOf<String, MutableList<Long>>()
        val yaml = output.resolve("profile.yaml")
        yaml.writeText("project:\n  jdk: '21'\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n")
        output.resolve("machine.txt").writeText(
            listOf("os.name", "os.arch", "os.version", "java.version", "java.vendor").joinToString("\n") {
                "$it=" + System.getProperty(it)
            } + "\nworkers=2, shared dependency cache, no build cache, single-use daemons\n"
        )

        fun run(dir: File, round: Int, name: String, args: List<String>): String {
            val format = dir.name.removePrefix("project_")
            val log = output.resolve("$round-$format-$name.log")
            val start = System.nanoTime()
            val process = ProcessBuilder(args).directory(dir).redirectErrorStream(true).redirectOutput(log).start()
            var peak = 0L
            try {
                while (!process.waitFor(250, TimeUnit.MILLISECONDS)) {
                    check(System.nanoTime() - start < TimeUnit.MINUTES.toNanos(45)) { "Timeout: $log" }
                    val ids = process.descendants().use { children ->
                        children.map { it.pid() }.toList() + process.pid()
                    }
                    val ps = ProcessBuilder("ps", "-o", "rss=", "-p", ids.joinToString(",")).start()
                    val rss = ps.inputStream.bufferedReader().useLines { lines ->
                        lines.sumOf { it.trim().toLongOrNull() ?: 0L }
                    }
                    ps.waitFor()
                    peak = maxOf(peak, rss)
                }
            } finally {
                if (process.isAlive) {
                    process.descendants().use { it.forEach { child -> child.destroyForcibly() } }
                    process.destroyForcibly()
                }
            }
            val elapsed = (System.nanoTime() - start) / 1000000
            val text = log.readText()
            val profile = dir.resolve("build/reports/profile").listFiles()
                ?.filter { it.extension == "html" }?.maxByOrNull { it.lastModified() }
            val config = if ("--profile" in args && profile != null) {
                profile.readText().substringAfter("Configuring Projects</td>", "")
                    .substringAfter("numeric\">", "NA").substringBefore("</td>")
            } else "NA"
            val tests = if ("test" in args) {
                dir.walk().filter { it.name.startsWith("TEST-") && it.extension == "xml" }.sumOf {
                    Regex("tests=\"(\\d+)\"").find(it.readText())?.groupValues?.get(1)?.toInt() ?: 0
                }
            } else 0
            val cacheState = when {
                "Configuration cache entry reused" in text -> "reused"
                "Configuration cache entry stored" in text -> "stored"
                else -> "NA"
            }
            val ok = process.exitValue() == 0 && ("test" !in args || "--dry-run" in args || tests > 0)
            samples.appendText("$round\t$format\t$name\t$elapsed\t$peak\t$config\t$tests\t$cacheState\t${if (ok) "OK" else "FAILED"}\n")
            if (!ok && !name.startsWith("cc") && !name.startsWith("ip")) error("Failed: $log")
            if (ok) times.getOrPut("$format\t$name") { mutableListOf() }.add(elapsed)
            return text
        }

        val root = output.resolve("fixtures")
        run(output, 0, "generate", listOf(
            cli.path, "generate-project", "--language", "all", "--type", "jvm", "--modules", size.toString(),
            "--layers", "3", "--versions-file", yaml.path, "--generate-unit-test", "--output-dir", root.path
        ))
        val builds = listOf("kts", "groovy", "xdl").map { root.resolve("project_$it") }
        for (path in listOf("fixture.properties", "gradle/wrapper/gradle-wrapper.properties", "gradle/wrapper/gradle-wrapper.jar")) {
            val files = builds.map { it.resolve(path) }
            check(files.all { file ->
                if (path == "fixture.properties") file.readLines().drop(1) == files.first().readLines().drop(1)
                else file.readBytes().contentEquals(files.first().readBytes())
            }) { "Unmatched $path" }
        }
        val base = listOf("./gradlew", "--no-daemon", "--no-scan", "--no-build-cache", "--max-workers=2", "--console=plain")
        val plain = base + listOf("--no-configuration-cache", "--profile")
        val reports = builds.map { dir ->
            val report = run(dir, 0, "dependencies", plain + listOf(":app:app:dependencies", "--configuration", "testRuntimeClasspath"))
            check("FAILED" !in report)
            report.substringAfter("testRuntimeClasspath - ").substringBefore("\n\n").also { check("junit" in it) }
        }
        check(reports.distinct().size == 1) { "Unmatched dependencies" }
        val dryRuns = builds.map { dir ->
            run(dir, 0, "plan", plain + listOf("assemble", "test", "--dry-run"))
                .lineSequence().filter { it.startsWith(":") && it.endsWith(" SKIPPED") }
                .filterNot { it.startsWith(":build-logic:") }.toSortedSet()
        }
        check(dryRuns.first().isNotEmpty() && dryRuns.distinct().size == 1) { "Unmatched task plans" }
        val path = builds.first().walk().first {
            "/src/main/" in it.path && it.extension == "kt" && !it.startsWith(builds.first().resolve("build-logic"))
        }.relativeTo(builds.first())
        val source = builds.first().resolve(path).readText()
        repeat(rounds) { round ->
            for (dir in if (round % 2 == 0) builds else builds.reversed()) {
                fun measure(name: String, vararg tasks: String) = run(dir, round, name, plain + tasks)
                val cache = dir.resolve(".benchmark-cache-$round")
                val help = plain + listOf("--project-cache-dir", cache.path, "help")
                run(dir, round, "help-cold", help)
                run(dir, round, "help-warm", help)
                if (smoke) continue
                measure("clean", "clean", "assemble", "test")
                measure("incremental", "assemble", "test")
                val target = dir.resolve(path)
                try {
                    for ((name, visibility) in listOf("non-abi" to "private", "abi" to "public")) {
                        target.writeText(source + "\n$visibility fun benchmarkProbe(): Int = 1\n")
                        measure(name, "assemble", "test")
                        target.writeText(source)
                        measure("restore-$name", "assemble", "test")
                    }
                } finally {
                    target.writeText(source)
                }
                for ((mode, flag) in listOf("cc" to "--configuration-cache", "ip" to "-Dorg.gradle.unsafe.isolated-projects=true")) {
                    for (attempt in 1..2) {
                        run(dir, round, "$mode-$attempt", base + listOf(flag, "-PbenchmarkRound=$round", "assemble", "test"))
                    }
                }
            }
        }
        val summary = output.resolve("summary.tsv")
        summary.writeText("format\tscenario\tn\tmedian_ms\tp90_ms\tstddev_ms\n")
        for ((key, values) in times) {
            val v = values.sorted()
            val n = v.size
            val median = (v[n / 2] + v[(n - 1) / 2]) / 2.0
            val mean = v.average()
            val deviation = sqrt(v.sumOf { (it - mean) * (it - mean) } / n)
            summary.appendText("$key\t$n\t$median\t${v[ceil(n * 0.9).toInt() - 1]}\t$deviation\n")
        }
    }
}
