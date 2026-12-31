# Official Gradle XDL Kotlin spike

Issue: [#571](https://github.com/cdsap/ProjectGenerator/issues/571).
This fixture tests the proposed distribution before adding generator support.
It does not change the generator's defaults, version catalog, or CLI.

## Provenance and version tuple

Starting point: [gradle/xdl-sample-build v0.5.0](https://github.com/gradle/xdl-sample-build/tree/v0.5.0),
tree `6d54bdd1a5a56ded29236039707f04053af324b3`.
The settings-level `pluginManagement.includedBuilds`, separate XDLS schema and XDL plugin
descriptor, and `Reaction<T, Project>.on(data, context, scope)` follow that sample.
Its reactions are Java; this fixture deliberately implements the reaction in Kotlin.
Its projects have no production sources; this fixture adds compiled sources and a test.

| Component | Fixture pin / observed local value |
| --- | --- |
| Distribution | Official `9.10.0-milestone-2`, revision `9189cfe237e5100aabc957c6fe61bd2df80fa2c9` |
| Distribution SHA-256 | `09b8d0b93a05563cf80b2ae86dfe285c7b6ae7cfb0dd3db400ebba5c7f20f83d` |
| Embedded Kotlin and reaction/consumer KGP | `2.4.21` (the sample's KGP pin) |
| Daemon JDK | JDK 21; local Homebrew OpenJDK `21.0.12.1`, aarch64 macOS |
| Reaction and generated-project target toolchain | JDK 21, local Homebrew OpenJDK `21.0.12.1` |
| Consumer tests | JUnit Jupiter `5.11.4`, Platform launcher `1.11.4` |
| SDK | No Android SDK for this JVM fixture |

The [official checksum endpoint](https://services.gradle.org/distributions/gradle-9.10.0-milestone-2-bin.zip.sha256)
was reachable and matched the sample and fixture pins on 2026-12-19 UTC. The wrapper
successfully downloaded and verified the official distribution. Each verification run
compares the endpoint to the committed pin and uses wrapper checksum verification on download.
The wrapper script and JAR are copied from this repository into a disposable build, while
the fixture's wrapper properties select the milestone. No wrapper binaries are vendored here.

## Reproduce

Install JDK 21, Bash, curl and Python 3. Set `JAVA_HOME` to the JDK installation, then run:

```bash
bash scripts/verify-xdl-spike.sh
```

Network access is needed for Gradle, the plugin portal and Maven Central. Toolchain
auto-download is disabled. Both the daemon and compilation target use the installed JDK 21.
All fixture builds, logs and Gradle caches stay under `build/xdl-spike/`; each invocation
copies [the fixture](../../scripts/fixtures/xdl-kotlin/) into a new `run.*` directory.
Remove `build/xdl-spike/` after collecting evidence if it is no longer needed.

The script checks the distribution and runs its wrapper version command, official
`xdl-gradle-sync sync` and `show`, language-server validation, `projects`, `assemble`,
and `test`. `spikeEnvironment` records the daemon runtime and resolved target toolchain;
`test --info` also records the Kotlin compiler and test execution environment.
The sync executable comes from `--print-tools-path`, so it uses this distribution,
not an unrelated executable on `PATH`.

The included build compiles its XDLS-generated facades and Kotlin reaction, packages
the plugin descriptor and schema, and resolves `local.kotlin-ecosystem` through plugin
management. There is no TestKit runner or injected plugin classpath. The consumer at
`:applications:consumer` imports `spike.Producer.Nested` from `:libraries:producer`,
then executes [ConsumerTest](../../scripts/fixtures/xdl-kotlin/applications/consumer/src/test/kotlin/spike/ConsumerTest.kt).

## Evidence and diagnostics

Local verification on 2026-12-19 UTC passed wrapper version, projects, assemble, test,
tooling sync and clean LSP validation. Schema codegen emitted three Java files (two
facades and a plugin carrier). Tooling sync reported three universes across two builds
and one schema project. The consumer XML reported **1 test, 0 failures, 0 errors, 0 skipped**.
The verifier requires the expected testcase, compiled reaction, compiled consumer and
nested producer classes, generated facade, and sync manifest; an empty test task cannot pass.

Repository regression checks also passed: `:project-generator:unitTest` (120 tests),
`:cli:test` (38 tests), and `ktlintCheck`. The fixture's Kotlin sources were additionally
formatted and checked with the repository's ktlint version; normal root source-set lint
does not discover Kotlin sources inside this standalone fixture.

For each `build/xdl-spike/run.*` evidence directory:

| Evidence | Relative path |
| --- | --- |
| Test results | `fixture/applications/consumer/build/test-results/test/TEST-spike.ConsumerTest.xml` |
| Test report | `fixture/applications/consumer/build/reports/tests/test/index.html` |
| Schema and carrier codegen | `fixture/build-logic/build/generated/xdl/` |
| Tooling manifest | `fixture/.gradle/xdl/lsp/multiverse-v1.manifest` |
| Wrapper/JDK/compiler/toolchain | `logs/wrapper-version.log`, `logs/java-version.log`, `logs/test.log` |
| Project graph and schema sync | `logs/projects.log`, `logs/tooling-sync.log`, `logs/tooling-schema.log` |
| Diagnostics and final assertion result | `logs/validation.json`, `logs/typo-validation.json`, `logs/typo-build.log`, `logs/result.txt` |

The negative probe changes `javaVersion` to `javaVersoin` in the disposable consumer
script and restores it afterwards. The build must fail and locate the unknown property at
`applications/consumer/build.gradle.xdl:2:3`. The LSP must exit 1 and return an error
with code `C-DID-YOU-MEAN`, line 2, column 3, and the suggestion `javaVersion`.
It also reports the now-missing required `javaVersion` at the root block. Exit 2 (a
tooling failure) is not accepted as successful negative evidence.

The [dedicated CI workflow](../../.github/workflows/xdl-spike.yml) runs this same
script on JDK 21 and uploads `xdl-9.10-m2-evidence`, including logs on failures, XML,
HTML test reports, generated schema facades and tooling metadata. Download that artifact
from the workflow run to follow the relative evidence paths above.
**Hosted CI publication is pending:** this worktree task does not push changes or run
remote workflows, so there is no hosted run/result URL to cite yet.

## Compatibility findings and remaining gates

- `xdl-gradle-plugin` is bundled in the milestone and resolves without a plugin version.
  Its generated Java facades are visible to Kotlin reaction compilation without manual
  source-set wiring. The reaction signature and optional-list `Provider` accessors used
  here are verified by compilation, rather than assumed from a proposed API.
- Project dependencies should use `DependencyHandler.project(mapOf("path" to path))`.
  Passing a `Project` instance directly worked but emitted a Gradle 10 deprecation during
  the initial probe; the fixture uses the supported notation.
- LSP validation needs `--root` for this nested build. Sync must precede validation to
  materialize the bootstrap and included-plugin schema universes.
- This pin is proven for this JVM fixture and KGP `2.4.21`. The generator's KGP `2.5.0`,
  Android, multiplatform, IDE UI import and configuration-cache compatibility remain
  untested. Official Tooling API schema sync is verified; a graphical IDE session is not.
- The full upstream sample additionally requires installed JDKs 17 and 21 and Android
  SDK platform 36, discovered through `ANDROID_HOME` or `local.properties`. Running
  that Android/multiplatform sample is outside this JVM probe.
- Obtain a passing hosted evidence artifact before treating the CI acceptance criterion
  as complete. Do not advance the generator's pin or expose an XDL flag on the strength
  of the JVM result alone; downstream compatibility work still needs its own evidence.
