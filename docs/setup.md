# 環境構築・実行手順

## 1. 必要環境

| Tool | Version | Check |
|---|---:|---|
| Git | 2.x | `git --version` |
| Java | 21 | `java -version` |
| Node.js | 20.19+ | `node --version` |
| npm | 10+ | `npm --version` |
| Docker Desktop / Engine | recent | `docker info` |

Gradle は wrapper を同梱しているため、別途 installation は不要です。

## 2. 環境変数

```bash
cp .env.example .env
```

PowerShell:

```powershell
Copy-Item .env.example .env
```

`.env` の `POSTGRES_PASSWORD` と `SPRING_DATASOURCE_PASSWORD` を同じ local value に変更します。`.env` は `.gitignore` 対象です。

## 3. PostgreSQL setup

Docker を使う場合:

```bash
docker compose up -d database
docker compose ps
```

host PostgreSQL を使う場合は DB `construction_scm` と user `scm_user` を作成し、`application-local.yml` または環境変数を合わせます。起動時に Flyway が `V1__create_tables.sql`、`V2__insert_seed_data.sql` を順番に適用します。

## 4. Backend local run

Windows:

```powershell
cd backend
.\gradlew.bat bootRun --args="--spring.profiles.active=local"
```

Linux / macOS:

```bash
cd backend
chmod +x gradlew
./gradlew bootRun --args='--spring.profiles.active=local'
```

確認:

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/api/projects
```

Swagger UI: <http://localhost:8080/swagger-ui.html>

## 5. Frontend local run

別 terminal で:

```bash
cd frontend
npm install
npm run dev
```

Frontend: <http://localhost:5173>

API URL を変更する場合:

```bash
VITE_API_BASE_URL=http://localhost:8080/api npm run dev
```

PowerShell:

```powershell
$env:VITE_API_BASE_URL='http://localhost:8080/api'
npm run dev
```

## 6. Docker full stack

```bash
docker compose up --build
```

起動順は PostgreSQL healthcheck、backend healthcheck、frontend です。

```bash
docker compose ps
docker compose logs -f backend
docker compose down
```

通常停止では named volume を保持します。データも初期化する場合だけ `docker compose down -v` を使います。

## 7. Test / build

```bash
cd backend && ./gradlew test
cd ../frontend && npm test && npm run build
cd .. && npm install && npx playwright install chromium && npm run screenshots
```

Windows backend は `.\gradlew.bat test` です。

## 8. よくある問題

### Backend が PostgreSQL に接続できない

- `docker compose ps` で `database` が healthy か確認する。
- `.env` の user / password と datasource settings を一致させる。
- port 5432 を別 PostgreSQL が使用していないか確認する。

### Flyway validation error

適用済み migration file は書き換えず、新しい `V3__...sql` を追加します。local sample data を破棄可能なら `docker compose down -v` 後に再作成できます。

### Frontend は表示されるが API 値が変わらない

API 停止時は読み取り用 fallback data を表示します。Network tab と `/api/health` を確認し、`VITE_API_BASE_URL` を修正してください。

### React Router の詳細 URL が 404

Docker image は `nginx.conf` の `try_files ... /index.html` を利用します。独自 proxy を使う場合も SPA fallback を設定してください。

### Playwright browser がない

```bash
npx playwright install chromium
```

Linux CI では `npx playwright install --with-deps chromium` を使います。

### Docker CLI はあるが daemon に接続できない

Docker Desktop / Engine を起動し、`docker info` が server version を返すことを確認します。`docker compose config` は daemon なしでも構文確認できますが、container 実行確認には daemon が必要です。

