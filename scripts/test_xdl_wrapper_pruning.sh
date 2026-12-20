#!/usr/bin/env bash
set -euo pipefail

cd "$(dirname "$0")/.."
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
resources=project-generator/src/main/resources
mkdir -p "$work/scripts" "$work/gradle/wrapper" "$work/$resources"
cp scripts/update_gradle_versions.sh "$work/scripts/"
cp -R "$resources/xdl" "$work/$resources/"
cp "$resources/supported-xdl-gradle-versions.txt" "$work/$resources/"
cd "$work"

# Exercise the real updater offline with a single fake stable release.
touch README.md gradlew.bat gradle/wrapper/gradle-wrapper.{jar,properties}
touch "$resources/gradle_8_0.zip"
printf '#!/bin/sh\nexit 0\n' > gradlew
cat > curl <<'CURL'
#!/bin/sh
echo '[{"version":"9.10.0-milestone-2"},{"version":"9.9.4"}]'
CURL
chmod +x gradlew curl
PATH="$PWD:$PATH" TARGET_MAJORS=9 MINORS_PER_MAJOR=1 bash scripts/update_gradle_versions.sh
test -f "$resources/gradle_9_9_4.zip"
test ! -e "$resources/gradle_8_0.zip"
test "$(cat "$resources/supported-gradle-versions.txt")" = 9.9.4
test "$(cat "$resources/supported-xdl-gradle-versions.txt")" = 9.10.0-milestone-2
unzip -tq "$resources/xdl/gradle_9_10_0-milestone-2.zip"
