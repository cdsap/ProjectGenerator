#!/usr/bin/env bash
set -euo pipefail

root="$(cd "$(dirname "$0")/.." && pwd)"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
cd "$work"

run_example() {
  local -a command
  read -r -a command < <(awk -v heading="$1" '
    $0 == heading { found = 1; next }
    found && /^## / { exit }
    found && /^\.\/projectGenerator / { print; exit }
  ' "$root/README.md")
  "$root/projectGenerator" "${command[@]:1}"
}

run_example '#### Example: Generate a project with custom options'
run_example '## Generate Unit Test'
