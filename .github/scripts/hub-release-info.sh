#!/usr/bin/env bash
# Works out which version and tag a release run is about, and prints key=value lines
# (the workflow appends them to $GITHUB_OUTPUT).
# Usage: hub-release-info.sh <slug> <tag> <kind>
#   <tag>   an existing tag (pushed tag or published release): vX.Y.Z[-beta.N|-alpha.N|-test.N], or empty
#   <kind>  release | beta | alpha | test, used only when <tag> is empty ("Run workflow"):
#           the tag is built from mod_version in gradle.properties; the number N counts up by itself
# Every tag ends with +<minecraft_version> (MrCrayfish style: v1.2.0+1.21.1, v1.2.0-beta.2+1.21.1), so
# branches for different Minecraft versions never collide. The tag must match mod_version and
# minecraft_version in gradle.properties, or the run stops.
# Output: tag, version, publish, version_type, hub_tag (<slug>-v<version>, the tag in the hub),
#         tag_exists (true when the tag is already in this repository)
# GRADLE_PROPERTIES overrides the properties file (used by the tests).
set -euo pipefail

slug="${1:-}"
tag="${2:-}"
kind="${3:-}"
props="${GRADLE_PROPERTIES:-gradle.properties}"
here="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

fail() { echo "$1" >&2; exit 1; }

[[ "$slug" =~ ^[a-z0-9]+(-[a-z0-9]+)*$ ]] || fail "Mod slug '$slug' is not valid (lower case letters, digits and dashes)."
[ -f "$props" ] || fail "There is no $props."

mod_version=$(grep -E '^mod_version[[:space:]]*=' "$props" | head -n1 | cut -d= -f2- | tr -d '[:space:]' || true)
[[ "$mod_version" =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]] || fail "mod_version in $props must look like 1.2.3, found '$mod_version'."

minecraft=$(grep -E '^minecraft_version[[:space:]]*=' "$props" | head -n1 | cut -d= -f2- | tr -d '[:space:]' || true)
[[ "$minecraft" =~ ^[0-9A-Za-z.]+$ ]] || fail "minecraft_version in $props is missing or has odd characters, found '$minecraft'."

if [ -z "$tag" ]; then
  case "$kind" in
    release) tag="v$mod_version+$minecraft" ;;
    beta|alpha|test)
      last=$(git tag --list "v$mod_version-$kind.*+$minecraft" | sed "s/^v$mod_version-$kind\.//;s/+$minecraft\$//" | grep -E '^[0-9]+$' | sort -n | tail -n1 || true)
      tag="v$mod_version-$kind.$(( ${last:-0} + 1 ))+$minecraft" ;;
    *) fail "Kind '$kind' is not allowed. Use release, beta, alpha or test." ;;
  esac
fi

info=$(bash "$here/release-info.sh" "$tag")
get() { echo "$info" | grep "^$1=" | cut -d= -f2-; }
version=$(get version)

if [ "${version%%[-+]*}" != "$mod_version" ]; then
  fail "Tag $tag does not match mod_version $mod_version in $props. Change one of them."
fi
if [ "${version##*+}" != "$minecraft" ] || [[ "$version" != *+* ]]; then
  fail "Tag $tag must end with +$minecraft (minecraft_version in $props), for example v$mod_version+$minecraft."
fi

if git rev-parse -q --verify "refs/tags/$tag" >/dev/null; then tag_exists=true; else tag_exists=false; fi

echo "tag=$tag"
echo "version=$version"
echo "publish=$(get publish)"
echo "version_type=$(get version_type)"
echo "hub_tag=$slug-v$version"
echo "tag_exists=$tag_exists"
