#!/usr/bin/env bash
set -e
cp -r "$(dirname "$0")/../fixtures/shop/." .
cp "$(dirname "$0")/changes.diff" .
