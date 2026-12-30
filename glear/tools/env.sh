#!/usr/bin/env bash
# Shared build environment for the glear (Minecraft 1.21.4) port.
#
# The sandbox has no access to Maven/Fabric repositories, so a normal Gradle
# Loom build is impossible. Instead we reuse artefacts that already exist
# inside this monorepo:
#   * Swerve/.gradle/loom-cache/minecraftMaven -> Mojang-mapped Minecraft 1.21.4
#   * Swerve/.gradle/loom-cache/remapped_mods   -> Fabric API 0.119.4+1.21.4
#   * Prestige/libs/compile                     -> loader/mixin/LWJGL/etc.
#   * tools/ecj/ctxo-jdt-analyzer-17.jar        -> ECJ (javac replacement)
#
# The ECJ compiler comes from the npm package @ctxo/lang-java-analyzer@0.13.0
# (it ships a prebuilt Eclipse JDT Core batch compiler). It is kept inside the
# repository so the build does not depend on the volatile /tmp directory.
set -euo pipefail

export JAVA_HOME=/usr/local/lib/python3.11/dist-packages/jdk4py/java-runtime

# Fallback for environments where jdk4py is installed elsewhere.
if [ ! -x "$JAVA_HOME/bin/java" ]; then
  _jdk4py_dir=$(python3 -c "import jdk4py, os; print(os.path.dirname(jdk4py.__file__))" 2>/dev/null || true)
  if [ -n "$_jdk4py_dir" ] && [ -x "$_jdk4py_dir/java-runtime/bin/java" ]; then
    JAVA_HOME="$_jdk4py_dir/java-runtime"
    export JAVA_HOME
  elif command -v java >/dev/null 2>&1; then
    JAVA_HOME=$(dirname "$(dirname "$(readlink -f "$(command -v java)")")")
    export JAVA_HOME
  else
    echo "No Java runtime found. Install one with: pip install --break-system-packages jdk4py" >&2
    exit 1
  fi
fi

ROOT=/home/user/GodWeer1
GLEAR=$ROOT/glear

ECJ_JAR="$GLEAR/tools/ecj/ctxo-jdt-analyzer-17.jar"

if [ ! -f "$ECJ_JAR" ]; then
  echo "ECJ compiler missing: $ECJ_JAR" >&2
  echo "Re-create it with:" >&2
  echo "  cd /tmp && npm pack @ctxo/lang-java-analyzer@0.13.0 && tar xzf ctxo-lang-java-analyzer-0.13.0.tgz" >&2
  echo "  mkdir -p $GLEAR/tools/ecj && cp package/jar/ctxo-jdt-analyzer-17.jar $GLEAR/tools/ecj/" >&2
  exit 1
fi

MC_JAR=$(find "$ROOT/Swerve/.gradle/loom-cache/minecraftMaven" -name '*.jar' ! -name '*.backup' | head -1)
FABRIC_JARS=$(find "$ROOT/Swerve/.gradle/loom-cache/remapped_mods" -name '*.jar' ! -name '*-sources.jar' | tr '\n' ':')
DEPS=$(find "$ROOT/Prestige/libs/compile" -name '*.jar' ! -name 'minecraft-compile.jar' | tr '\n' ':')

CP="$MC_JAR:$FABRIC_JARS$DEPS"
