#!/usr/bin/env bash
# Compiles and runs every solution. Usage: bash run-all.sh [topic-folder ...]
# Each program must finish within 10 seconds and exit normally.
set -u
cd "$(dirname "$0")"
folders=("$@")
[ ${#folders[@]} -eq 0 ] && folders=( [0-9][0-9]-*/ )

passed=0; failed=0
for dir in "${folders[@]}"; do
  dir="${dir%/}"
  out="$(mktemp -d)"
  echo "== $dir"
  if ! javac -encoding UTF-8 -d "$out" "$dir"/*.java; then
    echo "   COMPILE FAILED"; failed=$((failed + 1)); continue
  fi
  for file in "$dir"/*.java; do
    cls="$(basename "$file" .java)"
    if timeout 10 java -cp "$out" "$cls" > /dev/null 2>&1; then
      passed=$((passed + 1))
    else
      echo "   FAIL  $cls"; failed=$((failed + 1))
    fi
  done
  rm -rf "$out"
done
echo "Passed: $passed   Failed: $failed"
[ "$failed" -eq 0 ]
