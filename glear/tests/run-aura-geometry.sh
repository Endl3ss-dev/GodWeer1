#!/bin/sh
set -eu
cd "$(dirname "$0")/.."
out=$(mktemp -d)
trap 'rm -rf "$out"' EXIT HUP INT TERM
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" -Xlint:all -Werror -d "$out" \
  src/main/java/sg/ec/render/AuraGeometry.java tests/AuraGeometryHarness.java
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -cp "$out" sg.ec.render.AuraGeometryHarness
