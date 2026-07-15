#!/usr/bin/env bash
set -euo pipefail

# PostgreSQL を起動し、backend と frontend は各ターミナルで確認できるよう案内する。
docker compose up -d database
printf '%s\n' 'Database started.' 'Backend: cd backend && ./gradlew bootRun --args=--spring.profiles.active=local' 'Frontend: cd frontend && npm install && npm run dev'

