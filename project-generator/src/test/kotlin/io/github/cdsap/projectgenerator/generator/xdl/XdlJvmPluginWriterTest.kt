package io.github.cdsap.projectgenerator.generator.xdl

import io.github.cdsap.projectgenerator.generator.plugins.jvm.CompositeBuildJvmLib
import io.github.cdsap.projectgenerator.model.Kotlin
import io.github.cdsap.projectgenerator.model.Versions
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.io.TempDir
import java.io.File

class XdlJvmPluginWriterTest {
    @Test
    fun `generated plugin uses configured versions and JVM convention dependencies`(@TempDir root: File) {
        val versions = Versions(kotlin = Kotlin(kgp = "2.5.0", kotlinTest = "2.4.21"))
        XdlJvmPluginWriter.write(root, versions)

        val logic = root.resolve("build-logic")
        assertEquals(5, logic.walk().count { it.isFile })
        assertTrue(logic.resolve("settings.gradle.xdl").readText().contains("declarative-plugins"))
        assertTrue(logic.resolve("build.gradle.xdl").readText().contains("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0"))
        val descriptor = logic.resolve("src/main/xdl/io.github.cdsap.generated.jvm.xdl.xdl")
        assertTrue(descriptor.readText().contains(":com.logic.xdl.JvmReaction"))
        val schema = logic.resolve("src/main/xdl/jvm.xdls").readText()
        val reaction = logic.resolve("src/main/kotlin/com/logic/xdl/JvmReaction.kt").readText()
        val defaults = Regex("""(\w+): String = "([^"]+)"""").findAll(schema).associate {
            it.groupValues[1] to it.groupValues[2]
        }
        val actual = Regex("""dependencies.add\("(\w+)", data\.(\w+)\(\).get\(\)\)""").findAll(reaction).map {
            it.groupValues[1] to defaults.getValue(it.groupValues[2])
        }.toList()
        val expected = Regex("""add\("(\w+)", "([^"]+)"\)""").findAll(CompositeBuildJvmLib().get(versions)).map {
            it.groupValues[1] to it.groupValues[2]
        }.toList()
        assertEquals(5, expected.size)
        assertEquals(expected, actual)
    }

    @Test
    fun `invalid template input fails before writing`(@TempDir root: File) {
        assertThrows<IllegalArgumentException> {
            XdlJvmPluginWriter.write(root, Versions(kotlin = Kotlin(kotlinTest = "bad\"version")))
        }
        assertFalse(root.resolve("build-logic").exists())
    }
}
