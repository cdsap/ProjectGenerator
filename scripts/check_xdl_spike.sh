#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
cp -R scripts/fixtures/xdl-jvm/. "$work/"
cp gradlew "$work/"
mkdir -p "$work/gradle/wrapper"
cp gradle/wrapper/gradle-wrapper.jar "$work/gradle/wrapper/"
cd "$work"
version=9.10.0-milestone-2
cat > gradle/wrapper/gradle-wrapper.properties <<PROPERTIES
distributionUrl=https://services.gradle.org/distributions/gradle-$version-bin.zip
distributionSha256Sum=09b8d0b93a05563cf80b2ae86dfe285c7b6ae7cfb0dd3db400ebba5c7f20f83d
networkTimeout=60000
PROPERTIES

./gradlew --version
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
