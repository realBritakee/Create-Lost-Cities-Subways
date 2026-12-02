#!/usr/bin/env bash
# Checks .github/scripts/release-info.sh against allowed and forbidden tags.
# Run from the repository root: bash tests/test-release-info.sh
# Exits non-zero when any case fails.
set -uo pipefail

script=".github/scripts/release-info.sh"
failed=0

expect_ok() { # tag, expected output (lines joined by space)
  local out
  if ! out=$(bash "$script" "$1" 2>/dev/null | tr '\n' ' '); then
    echo "FAIL $1: exited with an error"; failed=1; return
  fi
  if [ "$out" != "$2 " ]; then
    echo "FAIL $1: got '$out', wanted '$2 '"; failed=1; return
  fi
  echo "ok   $1"
}

expect_error() { # tag
  if bash "$script" "$1" >/dev/null 2>&1; then
    echo "FAIL '$1': accepted, should be refused"; failed=1; return
  fi
  echo "ok   '$1' refused"
}

expect_ok "v1.2.3"          "version=1.2.3 publish=true version_type=release"
expect_ok "v10.0.12"        "version=10.0.12 publish=true version_type=release"
expect_ok "v1.2.3-beta.1"   "version=1.2.3-beta.1 publish=true version_type=beta"
expect_ok "v1.2.3-alpha.14" "version=1.2.3-alpha.14 publish=true version_type=alpha"
expect_ok "v1.2.3-test.0"   "version=1.2.3-test.0 publish=false version_type=none"

expect_ok "v1.2.3+1.21.1"       "version=1.2.3+1.21.1 publish=true version_type=release"
expect_ok "v1.2.3-beta.2+1.20.1" "version=1.2.3-beta.2+1.20.1 publish=true version_type=beta"
expect_ok "v1.2.3-test.1+1.21.1" "version=1.2.3-test.1+1.21.1 publish=false version_type=none"
expect_error "v1.2.3+"
expect_error "v1.2.3+1.21.1+2"
expect_error ""
expect_error "1.2.3"
expect_error "v1.2"
expect_error "v1.2.3-rc.1"
expect_error "v1.2.3-beta"
expect_error "v1.2.3-beta.1.2"
expect_error "v1.2.3-test.1 "
expect_error "release-1"

exit $failed
