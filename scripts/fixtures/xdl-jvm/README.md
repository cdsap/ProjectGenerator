# XDL JVM spike (#571)

From the repository root run `./scripts/check_xdl_spike.sh` with JDK 21 and network access to Gradle distributions, Maven Central and the plugin portal. No Android SDK is required. The runner copies the fixture into a temporary directory, unpacks the experimental wrapper bundle, verifies the wrapper JAR and distribution checksum pin and deletes the temporary copy on exit. The stable wrapper catalog stays unchanged.

## Local evidence, 19 December 2026

On macOS arm64 with Temurin 21.0.12.1+1-LTS for the daemon and Java 21 as the requested toolchain, Gradle 9.10.0-milestone-2 (embedded Kotlin 2.4.21) compiled the included Kotlin reaction. Dependency insight confirmed Kotlin Gradle plugin 2.5.0 on the included build runtime classpath.

- Code generation produced three facades. The settings default supplied javaVersion. The reaction mapped a typed project record to an implementation dependency on :libs:producer and an external string to JUnit 4.13.2.
- Wrapper projects, assemble and test succeeded. ConsumerTest ran once with zero skips, errors or failures.
- The bundled sync launcher needed invocation through sh on this machine. Sync reported three universes across two builds and wrote .gradle/xdl/lsp/multiverse-v1.manifest.
- Replacing the temporary consumer definition with an unknown field failed at consumer/build.gradle.xdl:1:13 as expected.

This fixture uses separate project and test dependency lists. A mixed dependency union, list merging with settings defaults, generator plugin parity and Android SDK compatibility remain untested. Repeat the checks on CI before promoting the pin. For upgrades, verify the new archive checksum and review the sync path and diagnostic location against the new distribution.

Reference: [Gradle XDL sample v0.5.0](https://github.com/gradle/xdl-sample-build/tree/v0.5.0).
