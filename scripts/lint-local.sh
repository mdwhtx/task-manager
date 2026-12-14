#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
src=${1:-src/main/java}
mkdir -p target/lint
javac --release 17 -Xlint:all -d target/lint $(find "$src" -name '*.java' | sort)
echo 'Static compiler checks completed.'
