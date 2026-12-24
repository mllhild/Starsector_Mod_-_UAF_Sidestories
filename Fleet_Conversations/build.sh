#!/usr/bin/env bash
# Builds jars/Fleet_Conversations.jar from src/ against the game's own jars.
# Usage: ./build.sh [path to the Starsector install folder]
set -e
HERE="$(cd "$(dirname "$0")" && pwd)"
GAME="${1:-${STARSECTOR_DIR:-/c/Users/mllhild/Desktop/Fractal Softworks/Starsector985rc9}}"
CORE="$GAME/starsector-core"
CP=""
winpath() { if command -v cygpath >/dev/null 2>&1; then cygpath -w "$1"; else echo "$1"; fi; }
SEP=":"; command -v cygpath >/dev/null 2>&1 && SEP=";"
for j in starfarer.api.jar starfarer_obf.jar fs.common_obf.jar json.jar log4j-1.2.9.jar lwjgl.jar lwjgl_util.jar janino.jar xstream-1.4.10.jar; do
  CP="$CP$(winpath "$CORE/$j")$SEP"
done
cd "$HERE"
OUT="build/classes"
rm -rf "$OUT"; mkdir -p "$OUT"
find src -name "*.java" > build/sources.txt
MSYS_NO_PATHCONV=1 javac --release 17 -encoding UTF-8 -nowarn -cp "$CP" -d "$OUT" @build/sources.txt
mkdir -p "$HERE/jars"
(cd "$OUT" && jar cf "$HERE/jars/Fleet_Conversations.jar" . 2>/dev/null || python -c "
import zipfile,os,sys
z=zipfile.ZipFile(sys.argv[1],'w',zipfile.ZIP_DEFLATED)
for r,d,f in os.walk('.'):
  for x in f:
    p=os.path.join(r,x); z.write(p,os.path.relpath(p,'.'))
z.close()" "$HERE/jars/Fleet_Conversations.jar")
echo "Built $HERE/jars/Fleet_Conversations.jar"
