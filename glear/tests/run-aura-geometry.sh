#!/bin/sh
set -eu
cd "$(dirname "$0")/.."
out=$(mktemp -d .aura-test.XXXXXX)
trap 'rm -rf "$out"' EXIT HUP INT TERM
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" -Xlint:all -Werror -d "$out" \
  src/main/java/sg/ec/render/AuraGeometry.java src/main/java/sg/ec/render/AuraSurface.java \
  tests/AuraGeometryHarness.java tests/AuraSurfaceHarness.java
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -cp "$out" sg.ec.render.AuraGeometryHarness
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -cp "$out" sg.ec.render.AuraSurfaceHarness
python3 tests/check-aura-wiring.py
