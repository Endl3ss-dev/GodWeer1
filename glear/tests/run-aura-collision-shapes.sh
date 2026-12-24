#!/bin/sh
# Reuse the Minecraft/dependency jars already resolved by Gradle; never starts the game.
set -eu
cd "$(dirname "$0")/.."
cache=${GRADLE_USER_HOME:-"$HOME/.gradle"}
minecraft=${AURA_MINECRAFT_JAR:-"$cache/caches/fabric-loom/26.2/minecraft-merged.jar"}
if [ ! -r "$minecraft" ] || [ ! -d "$cache/caches/modules-2/files-2.1" ]; then
  echo "Missing Minecraft 26.2 Gradle cache; run the project build to resolve it or set AURA_MINECRAFT_JAR and GRADLE_USER_HOME." >&2
  exit 1
fi
classpath="$minecraft:$(find "$cache/caches/modules-2/files-2.1" -type f -name '*.jar' -printf '%p:')"
out=$(mktemp -d .aura-shape-test.XXXXXX)
trap 'rm -rf "$out"' EXIT HUP INT TERM
"${JAVA_HOME:+$JAVA_HOME/bin/}javac" -Xlint:all -Werror -cp "$classpath" -d "$out" \
  src/main/java/sg/ec/render/AuraSurface.java tests/AuraCollisionShapeHarness.java \
  src/main/java/sg/ec/render/AuraGeometry.java src/main/java/sg/ec/render/AuraMesh.java tests/AuraMeshHarness.java
# Minecraft's default logging config would otherwise create logs/latest.log.
cat > "$out/log4j2.xml" <<'XML'
<Configuration status="OFF"><Appenders/><Loggers><Root level="off"/></Loggers></Configuration>
XML
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -Dlog4j2.configurationFile="$out/log4j2.xml" -cp "$out:$classpath" sg.ec.render.AuraCollisionShapeHarness
"${JAVA_HOME:+$JAVA_HOME/bin/}java" -Dlog4j2.configurationFile="$out/log4j2.xml" -cp "$out:$classpath" sg.ec.render.AuraMeshHarness
