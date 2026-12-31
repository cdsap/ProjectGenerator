#!/usr/bin/env bash
set -euo pipefail

repo=$(cd "$(dirname "$0")/.." && pwd)
output="$repo/build/xdl-spike"
mkdir -p "$output"
run=$(mktemp -d "$output/run.XXXXXX")
fixture="$run/fixture"
logs="$run/logs"
mkdir -p "$fixture" "$logs"
echo "XDL evidence: $run"

: "${JAVA_HOME:?Set JAVA_HOME to a JDK 21 installation}"
export GRADLE_USER_HOME="$output/gradle-user-home"
"$JAVA_HOME/bin/java" -version > "$logs/java-version.log" 2>&1
if ! grep -Eq 'version "21[.]' "$logs/java-version.log"; then
    echo "The spike requires daemon JDK 21; see $logs/java-version.log" >&2
    exit 1
fi

cp -R "$repo/scripts/fixtures/xdl-kotlin/." "$fixture/"
cp "$repo/gradlew" "$fixture/gradlew"
cp "$repo/gradle/wrapper/gradle-wrapper.jar" "$fixture/gradle/wrapper/gradle-wrapper.jar"
properties="$fixture/gradle/wrapper/gradle-wrapper.properties"
url=$(sed -n 's/^distributionUrl=//p' "$properties" | tr -d '\\')
checksum=$(sed -n 's/^distributionSha256Sum=//p' "$properties")
curl --fail --silent --show-error --location --max-time 60 "$url.sha256" > "$logs/distribution.sha256"
if [[ "$(cat "$logs/distribution.sha256")" != "$checksum" ]]; then
    echo "Official distribution checksum differs from the fixture pin" >&2
    exit 1
fi

gradle() {
    bash "$fixture/gradlew" -p "$fixture" --no-daemon --console=plain "$@"
}

gradle --version > "$logs/wrapper-version.log" 2>&1
grep -Fx 'Gradle 9.10.0-milestone-2' "$logs/wrapper-version.log"
tools=$(gradle --quiet --print-tools-path)
"$tools/bin/xdl-gradle-sync" sync "$fixture" > "$logs/tooling-sync.log" 2>&1
"$tools/bin/xdl-gradle-sync" show "$fixture" > "$logs/tooling-schema.log" 2>&1
"$tools/bin/xdl-lsp-client" validate --root "$fixture" \
    "$fixture/settings.gradle.xdl" \
    "$fixture/libraries/producer/build.gradle.xdl" \
    "$fixture/applications/consumer/build.gradle.xdl" \
    "$fixture/build-logic/src/main/xdl/kotlin-ecosystem.xdls" > "$logs/validation.json" 2> "$logs/validation.stderr"
gradle projects > "$logs/projects.log" 2>&1
gradle assemble > "$logs/assemble.log" 2>&1
gradle test spikeEnvironment --info > "$logs/test.log" 2>&1

consumer="$fixture/applications/consumer/build.gradle.xdl"
cp "$consumer" "$run/consumer.good"
restore_consumer() { cp "$run/consumer.good" "$consumer"; }
trap restore_consumer EXIT
sed 's/javaVersion/javaVersoin/' "$run/consumer.good" > "$consumer"
if gradle :applications:consumer:assemble > "$logs/typo-build.log" 2>&1; then
    echo "Misspelled XDL field unexpectedly built successfully" >&2
    exit 1
fi
set +e
"$tools/bin/xdl-lsp-client" validate --root "$fixture" "$consumer" > "$logs/typo-validation.json" 2> "$logs/typo-validation.stderr"
diagnostic_status=$?
set -e
if [[ "$diagnostic_status" != 1 ]]; then
    echo "Expected LSP diagnostics (exit 1), got $diagnostic_status" >&2
    exit 1
fi
restore_consumer
trap - EXIT

python3 - "$fixture" "$logs" <<'PY'
import json
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

fixture, logs = map(Path, sys.argv[1:])
xml = fixture / 'applications/consumer/build/test-results/test/TEST-spike.ConsumerTest.xml'
suite = ET.parse(xml).getroot()
assert int(suite.attrib['tests']) > 0, 'No tests executed'
assert all(int(suite.attrib[key]) == 0 for key in ('failures', 'errors', 'skipped')), suite.attrib
assert any(case.attrib['name'] == 'consumesNestedProducer()' for case in suite.findall('testcase'))
for relative in (
    'libraries/producer/build/classes/kotlin/main/spike/Producer$Nested.class',
    'applications/consumer/build/classes/kotlin/main/spike/ConsumerKt.class',
    'build-logic/build/classes/kotlin/main/local/kotlin/KotlinLibraryReaction.class',
    'build-logic/build/generated/xdl/java/local/kotlin/KotlinLibrary.java',
    '.gradle/xdl/lsp/multiverse-v1.manifest',
):
    assert (fixture / relative).is_file(), relative
assert json.loads((logs / 'validation.json').read_text()) == [], 'Clean fixture has diagnostics'
diagnostics = json.loads((logs / 'typo-validation.json').read_text())
assert any(
    item['code'] == 'C-DID-YOU-MEAN'
    and item['severity'] == 'error'
    and item['file'].endswith('/applications/consumer/build.gradle.xdl')
    and item['range']['line'] == 2 and item['range']['col'] == 3
    and 'javaVersoin' in item['message'] and 'javaVersion' in item['message']
    for item in diagnostics
), diagnostics
assert 'build.gradle.xdl:2:3:unknown property' in (logs / 'typo-build.log').read_text()
summary = 'PASS: compiled nested dependency; 1 passing consumer test; schema sync; located typo diagnostics\n'
(logs / 'result.txt').write_text(summary)
print(summary, end='')
PY
