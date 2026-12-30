#!/usr/bin/env bash
# Extracts a class from the locally cached Mojang-mapped Minecraft 1.21.4 jar and
# prints its members (or the bytecode of a method).
#
# usage: tools/mcdump.sh <fully.qualified.ClassName> [method-name]
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck source=env.sh
source "$HERE/env.sh"

CLASS="$1"
METHOD="${2:-}"
EXTRACT_DIR="${GLEAR}/build/mc-classes"
mkdir -p "$EXTRACT_DIR"

JAR="$MC_JAR"
rm -rf "$EXTRACT_DIR/net" "$EXTRACT_DIR/com" "$EXTRACT_DIR/org" 2>/dev/null || true
( cd "$EXTRACT_DIR" && unzip -o -q "$JAR" "${CLASS//.//}.class" )

FILE="$EXTRACT_DIR/${CLASS//.//}.class"
if [ ! -f "$FILE" ]; then
  echo "class not found in $JAR: $CLASS" >&2
  exit 1
fi

if [ -n "$METHOD" ]; then
  python3 "$HERE/javap.py" "$FILE" "$METHOD"
else
  python3 "$HERE/javap.py" "$FILE"
fi
