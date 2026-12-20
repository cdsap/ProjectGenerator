#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
cp -R scripts/fixtures/xdl-jvm/. "$work/"
resources=project-generator/src/main/resources
version=$(head -n 1 "$resources/supported-xdl-gradle-versions.txt")
unzip -q "$resources/xdl/gradle_${version//./_}.zip" -d "$work"
cd "$work"
echo '0a19f0b225cad18881192d30c147a04a2fd21749ab3ae0b6a92744a35b760f08  gradle/wrapper/gradle-wrapper.jar' | shasum -a 256 -c -
grep -Fx 'distributionSha256Sum=09b8d0b93a05563cf80b2ae86dfe285c7b6ae7cfb0dd3db400ebba5c7f20f83d' gradle/wrapper/gradle-wrapper.properties
./gradlew --version | tee version.log
grep -Fx "Gradle $version" version.log
if [[ ${1:-} == --wrapper-only ]]; then
    exit 0
fi
./gradlew projects assemble test
./gradlew :build-logic:dependencyInsight --configuration runtimeClasspath --dependency org.jetbrains.kotlin:kotlin-gradle-plugin > resolution.log
grep -E "^org.jetbrains.kotlin:kotlin-gradle-plugin:2\.5\.0([[:space:]]|$)" resolution.log
grep -F 'tests="1" skipped="0" failures="0" errors="0"' consumer/build/test-results/test/TEST-consumer.ConsumerTest.xml
tools=( "${GRADLE_USER_HOME:-$HOME/.gradle}"/wrapper/dists/gradle-"$version"-bin/*/gradle-"$version"/tools/bin/xdl-gradle-sync )
sh "${tools[0]}" sync .
test -s .gradle/xdl/lsp/multiverse-v*.manifest

printf 'jvmModule { unknownField 1 }\n' > consumer/build.gradle.xdl
if ./gradlew :consumer:assemble > diagnostic.log 2>&1; then
    echo 'Unexpected success for invalid XDL' >&2
    exit 1
fi
if ! grep -F "consumer/build.gradle.xdl:1:13:unknown property 'unknownField'" diagnostic.log; then
    cat diagnostic.log >&2
    exit 1
fi
echo "XDL spike passed, including the expected schema error."
