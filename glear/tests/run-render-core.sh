#!/bin/sh
# Run after compiling glear. No game, display, network or additional test dependencies.
set -eu
cd "$(dirname "$0")/.."
cache=${GRADLE_USER_HOME:-"$HOME/.gradle"}
minecraft=${AURA_MINECRAFT_JAR:-"$cache/caches/fabric-loom/26.2/minecraft-merged.jar"}
if [ ! -f build/classes/java/main/sg/ec/GlyphTable.class ] || [ ! -r "$minecraft" ] || [ ! -d "$cache/caches/modules-2/files-2.1" ]; then
  echo "Compile glear first using JDK 25 and the project dependencies. Set GRADLE_USER_HOME and AURA_MINECRAFT_JAR for a custom cache." >&2
  exit 1
fi
classpath="build/classes/java/main:build/classes/kotlin/main:$minecraft:$(find "$cache/caches/modules-2/files-2.1" -type f -name '*.jar' -printf '%p:')"
out=$(mktemp -d .render-test.XXXXXX)
trap 'rm -rf "$out"' EXIT HUP INT TERM
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" -proc:none -Xlint:all -Werror -cp "$classpath" -d "$out" tests/RenderCoreHarness.java
printf '%s\n' '<Configuration status="OFF"><Appenders/><Loggers><Root level="off"/></Loggers></Configuration>' > "$out/log4j2.xml"
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -Dlog4j2.configurationFile="$out/log4j2.xml" -cp "$out:$classpath" sg.ec.RenderCoreHarness
