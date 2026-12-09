#!/usr/bin/env bash
# Compiles and runs every standalone Java program in the repo.
# Usage:
#   bash run-all.sh                         -> everything
#   bash run-all.sh 01-DSA-Sheet            -> one section
#   bash run-all.sh 01-DSA-Sheet/12-Graphs  -> one topic
# A "standalone" program is any .java file outside a Maven project (src/ folders are skipped;
# those are built with Maven instead). Each program must finish within 10 seconds.
set -u
cd "$(dirname "$0")"
roots=("$@")
[ ${#roots[@]} -eq 0 ] && roots=(.)

# every folder that directly contains .java files, excluding Maven sources
mapfile -t folders < <(find "${roots[@]}" -name '*.java' -not -path '*/src/*' -not -path '*/.git/*' \
                         -printf '%h\n' | sort -u)

passed=0; failed=0
for dir in "${folders[@]}"; do
  out="$(mktemp -d)"
  echo "== ${dir#./}"
  if ! javac -encoding UTF-8 -d "$out" "$dir"/*.java; then
    echo "   COMPILE FAILED"; failed=$((failed + 1)); rm -rf "$out"; continue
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
