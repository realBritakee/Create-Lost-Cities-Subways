#!/usr/bin/env bash
# Tests .github/scripts/make-dist-targets.sh with fake target folders. Exits non-zero on any failure.
set -uo pipefail

here="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
script="$here/../.github/scripts/make-dist-targets.sh"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
fails=0

check() { # check <name> <expected exit> <command...>
  local name="$1" want="$2"; shift 2
  "$@" >"$work/out.txt" 2>&1; local got=$?
  if [ "$got" -eq "$want" ]; then echo "ok   $name"; else echo "FAIL $name (exit $got, wanted $want)"; cat "$work/out.txt"; fails=$((fails + 1)); fi
}

make_target() { # make_target <folder> <minecraft> <loader> [jar name]
  mkdir -p "$work/targets/$1/build/libs"
  printf 'minecraft_version=%s\nmod_loader=%s\nrequired_dependencies=create the-lost-cities\n' "$2" "$3" > "$work/targets/$1/gradle.properties"
  : > "$work/targets/$1/build/libs/${4:-mod-$1-1.0.0.jar}"
}

printf 'mod_version=1.0.0\n' > "$work/root.properties"
printf 'mod_version=1.0.0\n' > "$work/fabric.properties"
make_target forge-1.20.1 1.20.1 forge
make_target fabric-26.3 26.3 fabric
export TARGETS_DIR="$work/targets" DIST_DIR="$work/dist" ROOT_PROPERTIES="$work/root.properties" FABRIC_PROPERTIES="$work/fabric.properties"

check "two targets" 0 bash "$script"
grep -q '"file":"mod-fabric-26.3-1.0.0.jar","minecraft":\["26.3"\],"loaders":\["fabric"\],"required":\["create","the-lost-cities"\]' "$work/dist/targets.json" \
  && echo "ok   targets.json entry" || { echo "FAIL targets.json entry"; fails=$((fails + 1)); }
[ "$(ls "$work/dist"/*.jar | wc -l)" -eq 2 ] && echo "ok   two jars copied" || { echo "FAIL two jars copied"; fails=$((fails + 1)); }

printf 'mod_version=1.0.1\n' > "$work/fabric.properties"
check "fabric version differs" 1 bash "$script"
printf 'mod_version=1.0.0\n' > "$work/fabric.properties"

rm "$work/targets/forge-1.20.1/build/libs/"*.jar
check "missing jar" 1 bash "$script"
: > "$work/targets/forge-1.20.1/build/libs/mod-forge-1.20.1-1.0.0.jar"

make_target forge-1.19.2 1.20.1 forge
check "folder name mismatch" 1 bash "$script"
rm -rf "$work/targets/forge-1.19.2"

make_target neoforge-1.21.1 1.21.1 neoforge "mod-forge-1.20.1-1.0.0.jar"
check "same jar name twice" 1 bash "$script"

[ "$fails" -eq 0 ] || { echo "$fails check(s) failed."; exit 1; }
echo "All checks passed."
