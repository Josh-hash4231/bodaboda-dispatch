#!/usr/bin/env bash
# Compiles the project and packages a runnable jar. Needs a JDK (11 or newer).
set -euo pipefail
cd "$(dirname "$0")"
rm -rf out dist
mkdir -p out dist
javac --release 11 -d out $(find src -name '*.java')
jar --create --file dist/boda-dispatch.jar --main-class bodasystem.Main -C out .
echo "Built dist/boda-dispatch.jar"
