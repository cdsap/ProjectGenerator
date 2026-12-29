#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
version=$(head -n 1 project-generator/src/main/resources/supported-xdl-gradle-versions.txt)
./cli/projectGenerator generate-project --type jvm --language xdl --modules 10 --layers 3 \
    --generate-unit-test --output-dir "$work/jvm"
(
    cd "$work/jvm"
    ./gradlew projects assemble test --max-workers=2
    grep -lE 'tests="[1-9][0-9]*" skipped="0" failures="0" errors="0"' */*/build/test-results/test/TEST-*.xml > "$work/passed"
    echo "Passing test suites: $(wc -l < "$work/passed")"
)

if [[ ${1:-} == --smoke ]]; then
    exit 0
fi

(
    cd "$work/jvm"
    tools=( "${GRADLE_USER_HOME:-$HOME/.gradle}"/wrapper/dists/gradle-"$version"-bin/*/gradle-"$version"/tools/bin/xdl-gradle-sync )
    sh "${tools[0]}" sync .
    test -s .gradle/xdl/lsp/multiverse-v*.manifest
    printf 'jvmModule { unknownField 1 }\n' > app/app/build.gradle.xdl
    if ./gradlew :app:app:assemble > "$work/diagnostic" 2>&1; then
        echo 'Unexpected success for invalid XDL' >&2
        exit 1
    fi
    grep -F "app/app/build.gradle.xdl:1:13:unknown property 'unknownField'" "$work/diagnostic"
)

./cli/projectGenerator generate-project --type jvm --language xdl --modules 6 \
    --develocity-url https://example.invalid --output-dir "$work/scans"
(
    cd "$work/scans"
    cat > "$work/check-scans.init.gradle.kts" <<'KOTLIN'
gradle.settingsEvaluated {
    if (rootDir.name == "scans") {
        check(pluginManager.hasPlugin("com.gradle.develocity"))
        check(pluginManager.hasPlugin("com.gradle.common-custom-user-data-gradle-plugin"))
        check(pluginManager.hasPlugin("com.fueledbycaffeine.spotlight"))
    }
}
KOTLIN
    ./gradlew --no-scan --max-workers=2 -I "$work/check-scans.init.gradle.kts" help
)

printf 'project:\n  jdk: "21"\nadditionalSettingsPlugins: []\nadditionalBuildGradleRootPlugins: []\n' > "$work/minimal.yaml"
./cli/projectGenerator generate-project --type jvm --language xdl --modules 30 --layers 5 \
    --versions-file "$work/minimal.yaml" --output-dir "$work/minimal"
cd "$work/minimal"
test ! -f build.gradle.kts
./gradlew projects assemble test --max-workers=2
