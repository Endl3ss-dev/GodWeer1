#!/usr/bin/env bash
# Compiles the glear sources with ECJ against Minecraft 1.21.4 (Mojang mappings).
#
# Gradle/Loom cannot run here because the sandbox blocks every Maven host, so we
# reuse the artefacts already present in this monorepo (see tools/env.sh).
#
# tools/stubs holds compile-only stubs for LWJGL modules (glfw/stb) that are not
# reachable offline; they are compiled into a separate directory so they never
# end up in the mod jar.
#
# usage: tools/compile.sh [extra-ecj-args...]
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck source=env.sh
source "$HERE/env.sh"

OUT="$GLEAR/build/ecj-classes"
STUB_OUT="$GLEAR/build/ecj-stubs"
rm -rf "$OUT" "$STUB_OUT"
mkdir -p "$OUT" "$STUB_OUT"

# 1. compile-only stubs
if [ -d "$HERE/stubs" ]; then
  "$JAVA_HOME/bin/java" -Xmx1g -cp "$ECJ_JAR" org.eclipse.jdt.internal.compiler.batch.Main \
    -nowarn -proc:none -encoding UTF-8 \
    -source 21 -target 21 \
    -cp "$CP" \
    -d "$STUB_OUT" \
    "$HERE/stubs"
fi

SOURCES=("$GLEAR/src/main/java")
if [ -d "$GLEAR/src/client/java" ]; then
  SOURCES+=("$GLEAR/src/client/java")
fi

# 2. mod sources
"$JAVA_HOME/bin/java" -Xmx2g -cp "$ECJ_JAR" org.eclipse.jdt.internal.compiler.batch.Main \
  -nowarn -proc:none -encoding UTF-8 \
  -source 21 -target 21 \
  -cp "$STUB_OUT:$CP" \
  -d "$OUT" \
  "${SOURCES[@]}" "$@"
