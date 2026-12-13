#!/usr/bin/env bash
# Use a fresh SQLite settings store even when the host runs a real Zayit installation.
set -euo pipefail
cd "$(dirname "$0")/.."
root=$(mktemp -d "${TMPDIR:-/tmp}/zayit-widgets.XXXXXXXX")
export ZAYIT_E2E_OUT="$root" ZAYIT_E2E_USER_DB=isolated XDG_DATA_HOME="$root/data"
mkdir -p "$XDG_DATA_HOME"
printf 'Isolated widget test results and settings: %s\n' "$root"
exec ./gradlew :SeforimApp:jvmTest --tests '*WidgetDragUiTest' --tests '*HomeWidgets*' "$@"
