# Hosted generator

Run the backend with Node 22. The server probes its installed CLI once at startup by generating a small JVM project. `GET /api/capabilities` returns the XDL wrapper version in `xdlGradle`, or null when generation is unavailable. The web form can remain on an older backend during rollout.

The default image downloads the existing release, which does not support XDL. To use a release that includes XDL, set the Docker build argument `GENERATOR_VERSION` to its tag. To test this branch before release, run these commands from the repository root with JDK 17 on PATH and JAVA_HOME pointing to it.

```sh
./gradlew :cli:fatBinary
cp cli/projectGenerator backend/projectGenerator
docker build -t project-generator-backend backend
```

Supply `RECAPTCHA_SECRET_KEY` only at runtime. Hosted XDL accepts JVM requests up to 300 modules without Android options or Develocity. Unzip the download and run `./gradlew assemble test` in its root with JDK 23. Existing formats keep the projects_generated directory.

## HTTP and archive checks

With the CLI built, run these commands under JDK 23 with Node 22, zip and unzip installed. The integration test substitutes CAPTCHA verification locally and uses the real CLI and wrapper. Without TEST_GENERATOR_CLI, npm test runs only the argument checks.

```sh
cd backend
npm install
TEST_GENERATOR_CLI="$PWD/../cli/projectGenerator" npm test
```
