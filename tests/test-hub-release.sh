#!/usr/bin/env bash
# Checks hub-release-info.sh, read-changelog.sh and make-dist.sh in throw-away folders.
# Run from the repository root: bash tests/test-hub-release.sh
# Exits non-zero when any case fails. Needs bash, git and node.
set -uo pipefail

root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
scripts="$root/.github/scripts"
work="$(mktemp -d)"
trap 'rm -rf "$work"' EXIT
failed=0

pass() { echo "ok   $1"; }
fail() { echo "FAIL $1"; failed=1; }

# run <name> <expected exit: 0|1> <expected output, lines joined by space, or empty to skip> <command...>
run() {
  local name="$1" want_exit="$2" want_out="$3"; shift 3
  local out code
  out=$("$@" 2>/dev/null | tr '\n' ' '); code=${PIPESTATUS[0]}
  if [ "$code" -ne "$want_exit" ]; then fail "$name: exit $code, wanted $want_exit"; return; fi
  if [ -n "$want_out" ] && [ "$out" != "$want_out " ]; then fail "$name: got '$out', wanted '$want_out '"; return; fi
  pass "$name"
}

# --- hub-release-info.sh ---
repo="$work/repo"; mkdir "$repo"; cd "$repo" || exit 1
git init -q . && git config user.email t@example.com && git config user.name t
printf 'mod_version=1.2.0
minecraft_version=1.21.1
' > gradle.properties
git add gradle.properties && git commit -q -m "first change"
info() { bash "$scripts/hub-release-info.sh" "$@"; }

run "release from dispatch"  0 "tag=v1.2.0+1.21.1 version=1.2.0+1.21.1 publish=true version_type=release hub_tag=demo-v1.2.0+1.21.1 tag_exists=false" info demo "" release
run "first beta"             0 "tag=v1.2.0-beta.1+1.21.1 version=1.2.0-beta.1+1.21.1 publish=true version_type=beta hub_tag=demo-v1.2.0-beta.1+1.21.1 tag_exists=false" info demo "" beta
run "first test"             0 "tag=v1.2.0-test.1+1.21.1 version=1.2.0-test.1+1.21.1 publish=false version_type=none hub_tag=demo-v1.2.0-test.1+1.21.1 tag_exists=false" info demo "" test
git tag v1.2.0-beta.1+1.21.1; git tag v1.2.0-beta.9+1.21.1; git tag v1.2.0-beta.10+1.21.1; git tag v1.2.0-beta.40+1.20.1
run "beta counts up"         0 "tag=v1.2.0-beta.11+1.21.1 version=1.2.0-beta.11+1.21.1 publish=true version_type=beta hub_tag=demo-v1.2.0-beta.11+1.21.1 tag_exists=false" info demo "" beta
run "given tag, new"         0 "tag=v1.2.0-alpha.3+1.21.1 version=1.2.0-alpha.3+1.21.1 publish=true version_type=alpha hub_tag=demo-v1.2.0-alpha.3+1.21.1 tag_exists=false" info demo v1.2.0-alpha.3+1.21.1 ""
run "given tag, exists"      0 "tag=v1.2.0-beta.1+1.21.1 version=1.2.0-beta.1+1.21.1 publish=true version_type=beta hub_tag=demo-v1.2.0-beta.1+1.21.1 tag_exists=true" info demo v1.2.0-beta.1+1.21.1 ""
run "tag differs from gradle.properties" 1 "" info demo v1.3.0+1.21.1 ""
run "tag without minecraft suffix" 1 "" info demo v1.2.0 ""
run "tag for another minecraft version" 1 "" info demo v1.2.0+1.20.1 ""
run "bad tag"                1 "" info demo 1.2.0 ""
run "bad kind"               1 "" info demo "" rc
run "empty kind and tag"     1 "" info demo "" ""
run "bad slug"               1 "" info "Demo Mod" "" release
printf 'mod_version=1.2\n' > gradle.properties
run "bad mod_version"        1 "" info demo "" release
printf 'mod_version=1.2.0\n' > gradle.properties
run "no minecraft_version"   1 "" info demo "" release
rm gradle.properties
run "no gradle.properties"   1 "" info demo "" release

# --- read-changelog.sh ---
changelog() { bash "$scripts/read-changelog.sh" "$@"; }
cat > CHANGELOG.md <<'EOF'
# Changelog

## [Unreleased]

### Added
- Next thing.

## [1.1.0] - 2026-01-01

### Fixed
- Old fix.
EOF
run "unreleased section"     0 "### Added - Next thing." changelog 1.2.0
run "version section"        0 "### Fixed - Old fix." changelog 1.1.0
run "version section, minecraft suffix ignored" 0 "### Fixed - Old fix." changelog 1.1.0+1.20.1
run "test version shows the real notes" 0 "### Fixed - Old fix." changelog 1.1.0-test.1
run "test version with minecraft suffix" 0 "### Fixed - Old fix." changelog 1.1.0-test.2+1.21.1
run "beta version with minecraft suffix" 0 "### Fixed - Old fix." changelog 1.1.0-beta.1+1.20.1
run "exact: section found"   0 "### Fixed - Old fix." changelog --exact 1.1.0-test.1+1.21.1
run "exact: no Unreleased fallback" 1 "" changelog --exact 1.2.0
check() { bash "$scripts/check-changelog.sh" "$@"; }
run "check: release with section" 0 "CHANGELOG has a section for 1.1.0." check 1.1.0+1.21.1 release
run "check: release without section stops" 1 "" check 1.2.0+1.21.1 release
run "check: test without section only warns" 0 "::warning::CHANGELOG.md has no text under \"## [1.2.0]\". Raise the heading together with mod_version in gradle.properties." check 1.2.0-test.1+1.21.1 none
run "check: beta without section only warns" 0 "::warning::CHANGELOG.md has no text under \"## [1.2.0]\". Raise the heading together with mod_version in gradle.properties." check 1.2.0-beta.1+1.21.1 beta
run "check: missing argument" 1 "" check 1.2.0
printf '# Changelog\n\n## [Unreleased]\n\n## [1.1.0] - 2026-01-01\n\n## [1.0.0]\n- Older.\n' > CHANGELOG.md
run "check: empty section counts as missing" 1 "" check 1.1.0 release
printf '# Changelog\n\n## [Unreleased]\n\n## [1.1.0] - 2026-01-01\n- Old fix.\n' > CHANGELOG.md
echo x > file.txt; git add file.txt && git commit -q -m "second change"
run "empty unreleased falls back to commits since the last tag" 0 "- second change" changelog 1.2.0
rm CHANGELOG.md
run "no changelog file, commits" 0 "- second change" changelog 1.2.0
run "no version argument"    1 "" changelog

# --- make-dist.sh ---
dist() { BUILD_DIR="$work/libs" DIST_DIR="$work/dist" GRADLE_PROPERTIES="$work/props" bash "$scripts/make-dist.sh"; }
mkdir "$work/libs"
printf 'minecraft_version=1.21.1 1.21.4\nmod_loader=neoforge\nrequired_dependencies=create\n' > "$work/props"
run "no jar"                 1 "" dist
touch "$work/libs/demo-1.2.0.jar" "$work/libs/demo-1.2.0-sources.jar" "$work/libs/demo-1.2.0-dev.jar"
run "one jar, targets written" 0 "" dist
expected='{"jars":[{"file":"demo-1.2.0.jar","minecraft":["1.21.1","1.21.4"],"loaders":["neoforge"],"required":["create"],"optional":[]}]}'
if [ "$(cat "$work/dist/targets.json")" = "$expected" ]; then pass "targets.json content"; else fail "targets.json content: $(cat "$work/dist/targets.json")"; fi
node -e 'JSON.parse(require("fs").readFileSync(process.argv[1],"utf8"))' "$work/dist/targets.json" && pass "targets.json is valid JSON" || fail "targets.json is not valid JSON"
if [ "$(ls "$work/dist" | tr '\n' ' ')" = "demo-1.2.0.jar targets.json " ]; then pass "only the real jar is copied"; else fail "dist holds: $(ls "$work/dist" | tr '\n' ' ')"; fi
rm -rf "$work/dist"
printf 'minecraft_version=1.21.1\nmod_loader=spigot\n' > "$work/props"
run "unknown loader"         1 "" dist
rm -rf "$work/dist"
printf 'mod_loader=forge\n' > "$work/props"
run "missing minecraft_version" 1 "" dist
rm -rf "$work/dist"; mkdir "$work/dist"; echo '{"own":true}' > "$work/dist/targets.json"; touch "$work/libs/other.jar"
run "build's own targets.json is kept" 0 "" dist
if [ "$(cat "$work/dist/targets.json")" = '{"own":true}' ]; then pass "own targets.json untouched"; else fail "own targets.json was changed"; fi
rm -rf "$work/dist"
run "two jars, no targets.json" 1 "" dist

exit "$failed"
