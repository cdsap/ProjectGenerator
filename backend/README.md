# Hosted generator

Run the backend with Node 22. At startup the server probes its installed CLI by generating a small JVM project and each supported Android profile. `GET /api/capabilities` returns the XDL wrapper version in `xdlGradle`, or null when generation is unavailable, and `xdlAndroid: true` only when every hosted Android profile generates successfully. The web form can remain on an older backend during rollout.

The default image downloads the existing release, which does not support XDL. To use a release that includes XDL, set the Docker build argument `GENERATOR_VERSION` to its tag. To test this branch before release, run these commands from the repository root with JDK 17 on PATH and JAVA_HOME pointing to it.

```sh
./gradlew :cli:fatBinary
cp cli/projectGenerator backend/projectGenerator
docker build -t project-generator-backend backend
```

Supply `RECAPTCHA_SECRET_KEY` only at runtime. Hosted XDL accepts JVM and Android requests up to 300 modules without Develocity. Android supports no DI, Metro, Hilt, Room with no DI or Hilt, and KMP libraries without DI or Room.

Without an uploaded versions file, the backend supplies empty additional plugin lists and JDK 23 for Hilt or JDK 21 for other Android profiles. Uploaded YAML must provide those settings itself; the CLI validates version overrides before generation.

Unzip JVM downloads and run `./gradlew assemble test` in the root with JDK 23. For Android, install SDK platform 37.1 and Build Tools 37.0.0, use JDK 23 for Hilt or JDK 21 otherwise, and run `./gradlew assembleDebug testDebugUnitTest lintDebug`. KMP libraries use `testAndroidHostTest` for host tests. Existing formats keep the projects_generated directory.

## HTTP and archive checks

With the CLI built, run these commands under JDK 23 with Node 22, zip and unzip installed. The integration tests substitute CAPTCHA verification locally, build a downloaded JVM project, and inspect ZIP downloads for all six Android profiles. Android SDK builds are covered separately by the library E2E suite. Without TEST_GENERATOR_CLI, npm test runs the argument, error handling and workspace cleanup checks.

```sh
cd backend
npm install
TEST_GENERATOR_CLI="$PWD/../cli/projectGenerator" npm test
```
