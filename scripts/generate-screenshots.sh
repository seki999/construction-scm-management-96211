#!/usr/bin/env bash
set -euo pipefail

# 依存関係を揃えた後、Playwright が Vite を起動して5画面を撮影する。
npm install
npm --prefix frontend install
npx playwright install chromium
npm run screenshots

