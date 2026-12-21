# Matched JVM benchmarks

Use JDK 21 with JDK 23 available for the generator, a POSIX system with `ps`, and an otherwise idle machine. From the repository root run

```sh
./gradlew --no-scan :cli:fatBinary
./gradlew --no-scan -p scripts/xdl-benchmark benchmark -Pmodules=10 -Prepeats=1 -Psmoke
```

Remove `-Psmoke` for builds and cache trials. The manual XDL JVM benchmark workflow runs three rounds at 100, 250 or 1,000 requested modules. Each command has a 45-minute timeout. The generator also adds the app.

Each invocation generates one shared workload with optional plugins disabled. The generator verifies source and graph hashes. The harness compares fixture metadata, wrapper files, app test runtime dependencies and planned module tasks before measuring. Compare only within a run. Format order reverses each round.

Cold and warm help use a fresh project cache per round and then reuse it. Both share downloaded dependencies and use single-use daemons, two workers and no build cache. The clean build runs assembly and tests, followed by a no-edit build. The private and public function edits use the same source file across formats and restore the baseline between edits. Configuration cache and Isolated Projects run separately, twice each. Inspect cache outcomes and failures before drawing conclusions.

Under `projects_generated/benchmark-*`, samples.tsv records wall time, sampled process-tree RSS, Gradle profile configuration duration where available, XML test counts and cache outcomes. RSS samples every 250 ms can miss short peaks and exclude detached daemons. Logs retain task outcomes. Summary statistics use successful wall times, nearest-rank p90 and population standard deviation. A single smoke run is not performance evidence.
