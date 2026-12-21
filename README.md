# Project Generator
CLI generating modularized Gradle projects based on different shapes

![Demo](resources/demo.gif)

If you need to create small or medium projects (<300 modules), you can use the web generator: https://cdsap.github.io/ProjectGenerator/


# Usage
## CLI
### Install

#### Homebrew
```bash
brew tap cdsap/tap
brew trust cdsap/tap   # required on Homebrew 7+
brew install project-generator
```

#### Manual download
```
curl -L https://github.com/cdsap/ProjectGenerator/releases/download/v0.7.4/projectGenerator  --output projectGenerator
chmod 0755 projectGenerator
```
Requires a JDK on `PATH` (Java 23+).


### Modes

#### 1. Generate Project (default)
```bash
./projectGenerator generate-project --modules 100
```
This command generates a project with the specified shape, layers, and modules. All options below can be combined with this mode.

#### 2. Generate YAML Versions File
```bash
./projectGenerator generate-yaml-versions
```

This command generates a `versions.yaml` file template for custom dependency versions.
Then, you can use the versions.yaml in the `generate-project` command:
```
./projectGenerator generate-project --shape triangle --layers 5 --modules 100 --versions-file versions.yaml
```

### CLI Options
- `--shape`: triangle, rhombus, flat, rectangle, middle_bottleneck, inverse_triangle (default: rectangle)
- `--modules` (required): Number of modules to create
- `--layers`: Number of layers (default: 5)
- `--language`: kts (default), groovy, both, xdl (experimental JVM and Android) and all (experimental JVM)
- `--type`: android (default), jvm
- `--di`: hilt (default), metro, none
- `--classes-module`: Number of classes per module (minimum/default: 10)
- `--classes-module-type`: fixed (default), random
- `--type-of-string-resources`: normal (default), large
- `--generate-unit-test`: Generate unit tests (default: false)
- `--gradle`: gradle_9_9_4, gradle_9_8_2, gradle_9_7_1, gradle_8_14_8, gradle_8_13, gradle_8_12_1 (default: gradle_9_9_4)
- `--develocity`: Enables the Develocity build scan plugin (default: false). If --develocity-url is not specified, the build scan will be published to Gradle Scans.
- `--develocity-url`: Specify Develocity URL
- `--versions-file`: Path to a custom YAML file with dependency versions
- `--project-name`: Name of the project
- `--output-dir`: Output directory for the generated project. For `kts`, `groovy` and `xdl`, files are written directly there. For `both`, `project_kts` and `project_groovy` subdirectories are created inside it.
- `--room-database`: Enable Room database generation (default: false). Only for Android projects.
- `--android-kotlin-multiplatform-library`: For Android projects, generate Android library modules with `com.android.kotlin.multiplatform.library` instead of `com.android.library` (default: false).

Android projects use the default AGP version from `Versions()` unless you override it in `--versions-file`.

By default, projects are generated under `projects_generated/<projectName>/project_kts`, `project_groovy` or `project_xdl`. When `--output-dir` is provided, single-language projects are written directly to that directory.

#### Example: Generate a project with custom options
```bash
./projectGenerator generate-project --shape rhombus --modules 50 --layers 4 --language both --type jvm --classesModule 10 --classesModuleType random --typeOfStringResources large --generateUnitTest --gradle gradle_8_9 --develocity --versionsFile ./my_versions.yaml
```

## Library
```kotlin
val modules = 50
val shape = Shape.RHOMBUS
ProjectGenerator(
    modules = 50,
    shape =shape,
    language = Language.KTS,
    typeOfProjectRequested = TypeProjectRequested.ANDROID,
    classesPerModule = ClassesPerModule(ClassesPerModuleType.FIXED, 20),
    versions = Versions(project = Project(jdk = "17"), di = DependencyInjection.HILT),
    typeOfStringResources = TypeOfStringResources.LARGE,
    layers = 5,
    generateUnitTest = true,
    gradle = GradleWrapper(Gradle.fromValue("9.7.1")),
    projectRootPath = file.path
).write()

```
### Dependency
```
  implementation("io.github.cdsap:projectgenerator:0.7.4")
```

# Options

## `modules`
Number of modules to create in the project
## `layers`
Number of layers where the modules will be distributed.
## `shape`
Defines the shape of the project dependency graph based on the distribution of modules by layer. When generating a new
project, a `graph.dot` file is created in the root project folder containing the project dependency graph.
Current shapes supported:
### `triangle`
![Triangle](resources/triangle.png)
### `inverse_triangle`
![Triangle](resources/inverse_triangle.png)
### `rhombus`
![Rhombus](resources/rhombus.png)
### `rectangle` (default)
![Rectangle](resources/rectangle.png)
### `flat`
![Flat](resources/flat.png)
### `middle_bottleneck`
![Flat](resources/middle_bottleneck.png)

## `language`
### `kts`
**default**

The project generated includes modules build scripts in Kotlin DSL
### `groovy`
The project generated includes modules build scripts in Groovy
### `both`
Two projects will be generated using Kotlin DSL and Groovy

### `all` (experimental JVM comparison)

Use a fresh directory and the same XDL-compatible Gradle distribution for all three formats.

```bash
./projectGenerator generate-project --language all --type jvm --modules 10 --layers 3 \
  --generate-unit-test --output-dir ./projects_generated/comparison
```

The generator plans one graph, writes sources and tests once, then copies them to the other formats. Each sibling contains `graph.dot` and `fixture.properties` with the format, version inputs, wrapper distribution, shape, requested and actual module counts (including the app), and SHA-256 hashes of the graph and source tree. Generation checks all three hashes for agreement before writing the manifests. A new invocation can produce a different graph and different sources.

The XDL restrictions below also apply to `all`. To compare equivalent builds, run `./gradlew --no-build-cache projects assemble test :app:app:dependencies --configuration testRuntimeClasspath` in each sibling with the same JDK. Compare task outcomes and resolved dependencies before timing builds.

### `xdl` (experimental)
Generate a Kotlin/JVM build with Declarative Gradle settings and module files, plus an included `build-logic` project containing the schema and Kotlin reaction. Start with JDK 23 and a fresh output directory.

```bash
./projectGenerator generate-project --type jvm --language xdl --modules 10 --layers 3 \
  --generate-unit-test --output-dir ./projects_generated/xdl-demo
cd ./projects_generated/xdl-demo
./gradlew projects assemble test
```

- The experimental wrapper pins Gradle `9.10.0-milestone-2`. The CLI Gradle version overrides YAML, which overrides the format default. The library selects the same wrapper with `Language.XDL`.
- The validated profile uses Kotlin and kotlin-test 2.5.0, JUnit 4.13.2 and a JDK 23 or 21 toolchain. For JDK 21 set `project.jdk` to `"21"` in your versions file. The JVM convention and XDL profile both use coroutines 1.7.3 and Vintage 5.10.1.
- By default Spotlight is requested in `settings.gradle.xdl` and dependency analysis uses one root `build.gradle.kts`. To omit both optional plugins, pass a versions file containing `additionalSettingsPlugins: []` and `additionalBuildGradleRootPlugins: []` on separate lines.
- Custom plugins are unavailable in the JVM profile. Use a fresh directory when switching formats or plugin profiles. Regenerate the build when updating the experimental wrapper so the schema, plugin and tooling match.
- XDL supports Develocity 4.6.2 with Common Custom User Data 2.2 or 2.8.0. Use `--develocity` to enable the YAML `project.develocityUrl` or `--develocity-url https://your-server.example` to enable and override it. URLs must use HTTPS without credentials, queries or fragments.
- With Develocity enabled and no server URL, generated builds agree to the Gradle terms and use the public scan service. Run the generated wrapper with `--no-scan` to prevent publication. Leave both flags off to omit the scan plugins entirely.

#### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --language groovy
```

#### Android XDL validation

The experimental Android profile requires explicit `--di none` and a versions file disabling optional plugins. Use a fresh output directory.

```bash
printf 'project:\n  jdk: "21"\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n' > android-xdl.yaml
./projectGenerator generate-project --type android --language xdl --di none --modules 6 --layers 3 \
  --versions-file android-xdl.yaml --generate-unit-test --output-dir ./projects_generated/android-xdl
cd ./projects_generated/android-xdl
./gradlew --no-scan assembleDebug testDebugUnitTest lintDebug
```

The hosted generator remains JVM-only for XDL. The CI fixture uses an app and three Compose libraries with no DI, Room, KMP, Develocity or additional plugins.

Run `./gradlew --no-scan :project-generator:test --tests '*XdlAndroidE2EValidationTest'` with Temurin 21 and 23 installed, Android SDK platform 37.1 and Build Tools 37.0.0. The generated build targets JDK 21 with Gradle 9.10.0-milestone-2, AGP 9.5.3 and Kotlin 2.5.0. It runs `assembleDebug testDebugUnitTest lintDebug` and checks the APK resource table, a library AAR, lint reports and executed tests for both module types.

#### Android XDL KMP libraries

Add `--android-kotlin-multiplatform-library` to the Android XDL command above, or append this to its versions file:

```yaml
android:
  kotlinMultiplatformLibrary: true
```

Libraries use `androidMain` for Kotlin, manifests and resources, and `androidHostTest` for generated tests. The consuming application remains a regular Android app. Include `--generate-unit-test` to generate host tests.

The supported KMP tuple is Gradle **9.10.0-milestone-2**, AGP **9.5.3**, Kotlin and kotlin-test **2.5.0**, JDK **21**, Android SDK platform **37.1**, Build Tools **37.0.0**, and JUnit **4.13.2**. It requires `--di none`, no Room, default processor settings (KSP2), no Develocity and empty additional plugin lists. Other toolchain versions, DI modes and processor combinations are rejected for XDL before files are written; use `--language kts` for other profiles.

Run `./gradlew --no-scan :project-generator:test --tests '*XdlAndroidKmpE2EValidationTest'` with the same SDK and JDK installations. This SDK-backed test assembles three KMP library AARs and their Android app consumer, checks compiled library classes, packaged library resources and the APK resource table, then invokes `testAndroidHostTest` separately for each library. Every library must report a nonzero number of passing tests in XML, with zero failures or errors. Assembly alone does not establish host-test support.

## `output-dir`
Optional output directory for the generated project.

- For `--language kts`, `--language groovy` and `--language xdl`, project files are written directly into the provided directory.
- For `--language all`, the directory contains `project_kts`, `project_groovy` and `project_xdl`.
- For `--language both`, two subdirectories are created inside the provided directory: `project_kts` and `project_groovy`.

##### Example
```kotlin
./projectGenerator generate-project --modules 100 --output-dir .
```
## `type`
Type of project generated:
### `android`
**default**

Android project
### `jvm`
Kotlin-JVM project

#### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --type jvm
```

## Android-only options
### `--room-database`
Enable Room database generation in Android projects.

##### Example
```kotlin
./projectGenerator generate-project --type android --modules 100 --room-database
```

### `--android-kotlin-multiplatform-library`
Use the Android Kotlin Multiplatform library plugin for generated Android library modules.

##### Example
```kotlin
./projectGenerator generate-project --type android --modules 100 --android-kotlin-multiplatform-library
```

## `Classes Module`
Classes generated per module, options:
* classes: Classes to generate per module. Minimum and default 10.
* type:
  * Fixed(default): Each module will create n classes where n represents the argument `classes`.
  * Random: Each module will create between 10 and `classesPerModule.classes` classes.

#### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --classes-module-type random --classes-module 150
```

## String Resources type
### Normal
Each module generated includes 8 string resources in the file `strings.xml`. **Default**.

### Large
Each module generated includes 900 string resources in the file `strings.xml`

##### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --type-of-string-resources large
```
## Generate Unit Test
**default false**

If enabled, each module will generate n unit tests, where n is the argument `classes`

##### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --generate-unit-test true
```
## Gradle
Gradle used, versions supported:
* Gradle 9.x
  * 9.9.4
  * 9.8.2
  * 9.7.1
* Gradle 8.x
  * 8.14.8
  * 8.13
  * 8.12.1
* The newest bundled version is the default.

##### Example
```kotlin
./projectGenerator  generate-project  --shape triangle --layers 5 --modules 100 --gradle 8.13
```


## Versions
Example output versions.yaml:
```yaml
gradle: 9.9.4
project:
    develocity: 4.1
    jdk: 23
kotlin:
    kgp: 2.2.0
    ksp: 2.2.0-2.0.2
    coroutines: 1.10.2
    kotlinProcessor:
        processor: KSP
android:
    agp: 8.12.0
    androidxCore: 1.16.0
    appcompat: 1.7.1
    material: 1.12.0
    lifecycle: 2.9.2
    fragment: 1.8.8
    activity: 1.10.1
    constraintlayout: 2.2.1
    work: 2.10.3
    hilt: 2.56.2
    hiltAandroidx: 1.2.0
    composeBom: 2025.07.00
testing:
    junit4: 4.13.2
    junit5: 5.13.2
    truth: 1.4.4
    mockk: 1.14.5
    coreTesting: 2.2.0
    junitExt: 1.3.0
additionalSettingsPlugins:

additionalBuildGradleRootPlugins:
    - id: com.autonomousapps.dependency-analysis
      version: 2.19.0
      apply: true
```



## Libraries used
* [clikt](https://github.com/ajalt/clikt)
