#!/usr/bin/env bash
# Prints the release notes for a version. Usage: read-changelog.sh <version> [changelog file]
# Order: the section "## [<version>]" of CHANGELOG.md, then "## [Unreleased]", then the commit
# subjects since the last tag (at most 50). Never prints nothing.
set -euo pipefail

version="${1:-}"
file="${2:-CHANGELOG.md}"
[ -n "$version" ] || { echo "Usage: read-changelog.sh <version> [file]" >&2; exit 1; }

section() { # heading text -> body of that section, empty when missing
  [ -f "$file" ] || return 0
  awk -v h="$1" '
    /^## / { on = (index($0, "## [" h "]") == 1); next }
    on { print }
  ' "$file"
}

has_text() { [ -n "$(printf '%s' "$1" | tr -d '[:space:]')" ]; }

for heading in "$version" "${version%%+*}" "Unreleased"; do
  body=$(section "$heading")
  if has_text "$body"; then printf '%s\n' "$body" | awk 'NF { started = 1; while (blank-- > 0) print ""; blank = 0; print; next } started { blank++ }'; exit 0; fi
done

last=$(git describe --tags --abbrev=0 2>/dev/null || true)
range="${last:+$last..}HEAD"
commits=$(git log "$range" --no-merges --pretty='- %s' -n 50 2>/dev/null || true)
if has_text "$commits"; then printf '%s\n' "$commits"; else echo "No changelog entry for $version."; fi
