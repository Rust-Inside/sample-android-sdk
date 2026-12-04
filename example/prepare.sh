#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p vendor/sample-rust-core-android
archive="$(mktemp)"
trap 'rm -f "$archive"' EXIT
curl --fail --silent --show-error --location --retry 3 \
  https://github.com/Rust-Inside/sample-android-sdk/releases/download/v0.3.0/sample-rust-core-android-0.3.0.tar.gz \
  --output "$archive"
tar -xzf "$archive" -C vendor/sample-rust-core-android
