#!/usr/bin/env bash
# Collects the jars of every target into dist/ and writes dist/targets.json for the hub.
# One jar per folder targets/<loader>-<minecraft>/, found in targets/<name>/build/libs.
# Each target's gradle.properties gives: minecraft_version, mod_loader, and optionally
# required_dependencies / optional_dependencies (project slugs separated by spaces).
# Stops when a target has no jar, or when the Fabric build's mod_version differs from the root one.
# TARGETS_DIR, DIST_DIR and ROOT_PROPERTIES override the folders and file (used by the tests).
set -euo pipefail

targets="${TARGETS_DIR:-targets}"
dist="${DIST_DIR:-dist}"
root_props="${ROOT_PROPERTIES:-gradle.properties}"
fabric_props="${FABRIC_PROPERTIES:-fabric/gradle.properties}"

fail() { echo "$1" >&2; exit 1; }

prop() { # prop <file> <key>
  grep -E "^$2[[:space:]]*=" "$1" 2>/dev/null | head -n1 | cut -d= -f2- | sed 's/^[[:space:]]*//;s/[[:space:]]*$//' || true
}

json_list() { # "a b c" -> ["a","b","c"]
  local out="" item
  for item in $1; do out="${out:+$out,}\"$item\""; done
  printf '[%s]' "$out"
}

root_version=$(prop "$root_props" mod_version)
if [ -f "$fabric_props" ]; then
  [ "$(prop "$fabric_props" mod_version)" = "$root_version" ] \
    || fail "mod_version in $fabric_props differs from $root_props ($root_version). Change both."
fi

rm -rf "$dist"
mkdir -p "$dist"
entries=""
count=0
for dir in "$targets"/*/; do
  name=$(basename "$dir")
  props="$dir/gradle.properties"
  [ -f "$props" ] || fail "$name has no gradle.properties."
  minecraft=$(prop "$props" minecraft_version); loader=$(prop "$props" mod_loader)
  [ -n "$minecraft" ] || fail "minecraft_version is missing in $props."
  case "$loader" in fabric|forge|neoforge|quilt) ;; *) fail "mod_loader in $props must be fabric, forge, neoforge or quilt, found '$loader'." ;; esac
  [ "$name" = "$loader-$minecraft" ] || fail "Folder $name does not match mod_loader and minecraft_version ($loader-$minecraft)."

  jars=()
  for jar in "$dir"build/libs/*.jar; do
    [ -e "$jar" ] || continue
    case "$jar" in *-sources.jar|*-javadoc.jar|*-dev.jar) continue ;; esac
    jars+=("$jar")
  done
  [ "${#jars[@]}" -eq 1 ] || fail "$name: expected exactly one jar in ${dir}build/libs, found ${#jars[@]}."
  jar_name=$(basename "${jars[0]}")
  [ ! -e "$dist/$jar_name" ] || fail "Two targets produce the jar name $jar_name."
  cp "${jars[0]}" "$dist/"

  entries="${entries:+$entries,}$(printf '{"file":"%s","minecraft":%s,"loaders":["%s"],"required":%s,"optional":%s}' \
    "$jar_name" "$(json_list "$minecraft")" "$loader" \
    "$(json_list "$(prop "$props" required_dependencies)")" "$(json_list "$(prop "$props" optional_dependencies)")")"
  count=$((count + 1))
done
[ "$count" -gt 0 ] || fail "No target found in $targets."

printf '{"jars":[%s]}\n' "$entries" > "$dist/targets.json"
echo "Wrote $dist/targets.json for $count jars."
