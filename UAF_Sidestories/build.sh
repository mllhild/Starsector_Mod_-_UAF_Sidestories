#!/usr/bin/env bash
# Builds jars/UAF_Sidestories.jar from src/ against the game's own jars.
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
# Console Commands (optional, for the ss_setrelation command)
CONSOLE_JAR="$GAME/mods/Console Commands/jars/lw_Console.jar"
if [ -f "$CONSOLE_JAR" ]; then CP="$CP$(winpath "$CONSOLE_JAR")$SEP"; fi
# Fleet Conversations (this repository), which the Fleet tab dialogue uses. Built first.
bash "$HERE/../Fleet_Conversations/build.sh" "$GAME"
CP="$CP$(winpath "$HERE/../Fleet_Conversations/jars/Fleet_Conversations.jar")$SEP"
# Nexerelin (optional at run time, see src/uafss/nex): its jar if installed, otherwise the stand-ins in stubs/
NEX_JAR="$GAME/mods/Nexerelin/jars/ExerelinCore.jar"
cd "$HERE"
if [ -f "$NEX_JAR" ]; then CP="$CP$(winpath "$NEX_JAR")$SEP"; else
  rm -rf build/stubs; mkdir -p build/stubs
  find stubs -name "*.java" > build/stubs.txt
  MSYS_NO_PATHCONV=1 javac --release 17 -encoding UTF-8 -nowarn -cp "$CP" -d build/stubs @build/stubs.txt
  CP="$CP$(winpath "$HERE/build/stubs")$SEP"
fi
OUT="build/classes"
rm -rf "$OUT"; mkdir -p "$OUT"
if [ -f "$CONSOLE_JAR" ]; then find src -name "*.java" > build/sources.txt; else find src -name "*.java" -not -path "*/console/*" > build/sources.txt; fi
MSYS_NO_PATHCONV=1 javac --release 17 -encoding UTF-8 -nowarn -cp "$CP" -d "$OUT" @build/sources.txt
mkdir -p "$HERE/jars"
(cd "$OUT" && jar cf "$HERE/jars/UAF_Sidestories.jar" . 2>/dev/null || python -c "
import zipfile,os,sys
z=zipfile.ZipFile(sys.argv[1],'w',zipfile.ZIP_DEFLATED)
for r,d,f in os.walk('.'):
  for x in f:
    p=os.path.join(r,x); z.write(p,os.path.relpath(p,'.'))
z.close()" "$HERE/jars/UAF_Sidestories.jar")
echo "Built $HERE/jars/UAF_Sidestories.jar"
