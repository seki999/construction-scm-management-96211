# construction-scm-management-96211

建設業向け SCM（Supply Chain Management）のプロジェクト・発注・サプライヤー管理と、現行システムからのリプレイスを想定したデータ移行を扱う portfolio sample です。Java / Spring Boot / React / SPA を用いたフルスクラッチ開発について、要件整理、基本設計、詳細設計、実装、テストまでを一つの GitHub リポジトリで示します。

> このリポジトリは技術検証用です。実在する顧客名、会社名、案件名、業務データ、認証情報は含みません。

## 実行画面

### SCM オペレーション概要

![ダッシュボード](screenshots/dashboard.png)

### プロジェクト管理

![プロジェクト管理](screenshots/projects.png)

### 発注管理

![発注管理](screenshots/purchase-orders.png)

### リプレイス / データ移行結果

![データ移行結果](screenshots/migration-result.png)

### テスト / システム状態

![テスト結果](screenshots/test-result.png)

画像は placeholder ではなく、Playwright が実際の React SPA の5ルートを開いて生成した PNG です。再生成方法は[スクリーンショット](#スクリーンショット生成)を参照してください。

## 案件技術スタックとの対応

| 案件の技術・業務キーワード | このリポジトリでの対応 |
|---|---|
| Java | Java 21 の backend application |
| Spring Boot | REST API、validation、business logic、JPA |
| React | TypeScript による SPA frontend |
| JavaScript Framework / SPA | React Router、API client、form validation、component 設計 |
| Vue.js / Angular | 必要スキル中の代替 SPA framework として比較のみ。実装は React に統一 |
| SCM | Project、Purchase Order、Supplier の関連管理 |
| プロジェクト単位の管理 | Project module、予算・発注コスト集計 |
| 発注管理 | Purchase Order module、状態・金額・納期管理 |
| 現行システムからのリプレイス | Migration mock module、取込・変換・検証・エラー記録 |
| 要件定義に基づく設計 | `docs/architecture.md`、`docs/technical-design.md` |
| 実装 / フルスクラッチ開発 | `backend/`、`frontend/` をレイヤー別に実装 |
| テスト | backend unit / API / integration、frontend component、E2E |

Vue.js / Angular は必要スキル中の代替 SPA フレームワークとして記載されているため、本 sample では比較表のみ記載し、実装は React に統一しています。

## 案件明記技術と portfolio 補完技術

### 案件に明記されている範囲

- Java、Spring Boot
- React、SPA、JavaScript Framework
- Vue.js、Angular（代替 SPA framework の候補）
- 建設業向け管理システム、SCM
- プロジェクト単位の管理、発注管理
- 現行システムからのリプレイス
- 要件定義に基づく設計、実装、フルスクラッチ開発、テスト

### sample 完整性のために追加した範囲

| 追加技術 | 位置づけ |
|---|---|
| PostgreSQL 17 | 永続化・リレーショナル整合性の再現 |
| Docker / Docker Compose | frontend / backend / DB の再現可能な起動 |
| GitHub Actions | build・test・screenshot の品質確認 |
| OpenAPI / Swagger | REST API 契約の対話的確認 |
| Flyway | schema と seed data のバージョン管理 |
| Playwright | 主要5画面の E2E / screenshot |
| mock login / role | `X-Mock-Role` による画面・API接続確認 |

DB は案件中に明記されていませんが、管理システム sample としてローカル実行しやすくするため PostgreSQL を追加しています。

認証方式は案件中未明記のため、この sample では簡易 mock login として実装しています。

Docker は案件中に明記されていませんが、sample をローカルで再現しやすくするために追加しています。

GitHub Actions は案件中に明記されていませんが、portfolio sample として品質確認を示すために追加しています。

## システム構成

```mermaid
flowchart LR
    U["User / Operator"] -->|"mock login / role"| SPA["React SPA"]
    SPA -->|"REST / JSON"| API["Spring Boot API"]
    API --> PS["Project Service"]
    API --> POS["Purchase Order Service"]
    API --> SS["Supplier Service"]
    API --> MS["Migration Service"]
    PS --> DB[("PostgreSQL")]
    POS --> DB
    SS --> DB
    MS --> DB
    CI["Test / GitHub Actions"] --> SPA
    CI --> API
    CI -->|"Flyway / integration"| DB
```

詳細は [architecture.md](docs/architecture.md) を参照してください。

## 主要機能

- Dashboard: プロジェクト数、発注件数、今月発注額、移行件数、最近の発注、system health
- Project 管理: 検索・状態 filter、登録・更新、詳細、予算消化、関連発注
- Purchase Order 管理: project / supplier / status filter、登録・編集、金額・納期 validation
- Supplier 管理: 取引状態、関連発注件数、累計金額
- Replacement / Migration mock: 旧データ取込、形式変換、整合性検証、結果・エラー一覧
- Test Status: backend / API / DB / frontend / migration / E2E の品質パネル
- REST API: validation、統一 error response、OpenAPI / Swagger UI
- Mock login: `X-Mock-Role: OPERATOR|VIEWER` の反映確認

## 技術構成

| Layer | Technology |
|---|---|
| Frontend | React 19.2、TypeScript 5.9、Vite 8、React Router 7 |
| Backend | Java 21、Spring Boot 4.0、Spring Web、Validation、Data JPA |
| Database | PostgreSQL 17、Flyway |
| API docs | springdoc-openapi / Swagger UI |
| Test | JUnit 5、Mockito、MockMvc、H2、Vitest、React Testing Library、Playwright |
| DevOps | Docker、Docker Compose、GitHub Actions |

### 技術選択の理由

- React: コンポーネント分割と状態駆動 UI により、一覧・詳細・フォームが多い管理 SPA を保守しやすい。
- Java / Spring Boot: validation、transaction、JPA、例外処理をレイヤー化し、企業向け REST API の責務を明確にできる。
- PostgreSQL: 外部キー、制約、NUMERIC 型により SCM の金額・関連データを安全に表現できる。
- Flyway: schema と seed の適用順序をコードレビュー可能にする。
- Docker Compose: OS 差を抑えて frontend / API / DB を同じ手順で起動できる。
- GitHub Actions: push / pull request ごとの品質 gate を再現できる。
- Playwright: route 単位で UI 描画を検証し、README の画像生成も自動化できる。

## ディレクトリ構造

```text
construction-scm-management-96211/
├─ backend/       Spring Boot API、Flyway、JUnit / MockMvc / integration test
├─ frontend/      React SPA、API client、forms、Vitest component test
├─ e2e/           Playwright 設定と5画面の screenshot test
├─ docs/          architecture、technical design、setup、replacement、test plan
├─ screenshots/   実画面から生成した README 用 PNG
├─ scripts/       Linux/macOS 用の起動・撮影補助スクリプト
├─ .github/       GitHub Actions workflow
├─ docker-compose.yml
└─ .env.example
```

ファイル単位の説明は [project-structure.md](docs/project-structure.md) にあります。

## ローカル実行

### 必要環境

- Java 21
- Node.js 20.19 以上、npm 10 以上
- PostgreSQL 17（DB だけ Docker を利用してもよい）

### 1. 環境変数

```bash
cp .env.example .env
```

`.env.example` は値の形式を示すだけです。公開環境では必ず password を変更してください。

### 2. PostgreSQL

```bash
docker compose up -d database
```

### 3. Backend

Windows PowerShell:

```powershell
cd backend
.\gradlew.bat bootRun --args="--spring.profiles.active=local"
```

Linux / macOS:

```bash
cd backend
./gradlew bootRun --args='--spring.profiles.active=local'
```

- API: <http://localhost:8080/api/health>
- Swagger UI: <http://localhost:8080/swagger-ui.html>

### 4. Frontend

```bash
cd frontend
npm install
npm run dev
```

- Frontend: <http://localhost:5173>
- API URL: `VITE_API_BASE_URL`、未指定時は `http://localhost:8080/api`

API 停止時は表示確認用の中立 fallback data に切り替わります。登録・更新 API の確認時は backend を起動してください。

## Docker Compose 実行

```bash
docker compose up --build
```

| Service | URL / Connection |
|---|---|
| Frontend | <http://localhost:5173> |
| Backend API | <http://localhost:8080/api/health> |
| Swagger UI | <http://localhost:8080/swagger-ui.html> |
| PostgreSQL | `localhost:5432/construction_scm` |

停止:

```bash
docker compose down
```

DB volume も削除する場合だけ `docker compose down -v` を使用してください。

## API 一覧

| Method | Path | Purpose |
|---|---|---|
| GET | `/api/health` | health check |
| GET | `/api/dashboard` | KPI と最近の発注 |
| GET / POST | `/api/projects` | Project 一覧 / 登録 |
| GET / PUT | `/api/projects/{projectId}` | Project 詳細 / 更新 |
| GET | `/api/projects/{projectId}/summary` | 予算・発注額・残予算 |
| GET | `/api/projects/{projectId}/purchase-orders` | Project 別発注 |
| GET / POST | `/api/purchase-orders` | 発注一覧 / 登録 |
| GET / PUT | `/api/purchase-orders/{orderId}` | 発注詳細 / 更新 |
| GET / POST | `/api/suppliers` | Supplier 一覧 / 登録 |
| GET | `/api/suppliers/{supplierId}` | Supplier 詳細 |
| POST | `/api/migration/import` | 旧形式 record の mock 取込 |
| GET | `/api/migration/results` | 移行件数サマリー |
| GET | `/api/migration/errors` | 移行エラー一覧 |

### Migration mock の確認例

```bash
curl -X POST http://localhost:8080/api/migration/import \
  -H 'Content-Type: application/json' \
  -H 'X-Mock-Role: OPERATOR' \
  -d '{
    "jobName":"旧SCM差分移行",
    "records":[
      {"sourceRecordId":"LEGACY-PJ-100","recordType":"project","payload":"{masked:true}","valid":true},
      {"sourceRecordId":"LEGACY-PO-200","recordType":"purchaseOrder","payload":"{masked:true}","valid":false}
    ]
  }'

curl http://localhost:8080/api/migration/results
curl http://localhost:8080/api/migration/errors
```

`valid=false` の record は、変換後に `migration_error_records` へ格納されます。実 payload の代わりにマスキング済み値だけを使用します。

## テスト

### Backend unit / API / integration / migration

```bash
cd backend
./gradlew test
```

Windows は `./gradlew` を `.\gradlew.bat` に置き換えます。テスト profile は PostgreSQL compatibility mode の H2 に Flyway を適用するため、外部 DB なしで repository・migration integration test まで実行できます。

### Frontend component

```bash
cd frontend
npm install
npm test
npm run build
```

### E2E / スクリーンショット

```bash
npm install
npm --prefix frontend install
npx playwright install chromium
npm run screenshots
```

または Linux / macOS で:

```bash
./scripts/generate-screenshots.sh
```

GitHub Actions は backend test、frontend test/build、Playwright screenshot を独立 job で実行します。

## スクリーンショット生成

`e2e/screenshot.spec.ts` は Vite を起動し、`/`、`/projects`、`/purchase-orders`、`/migration`、`/test-status` に直接遷移します。見出しの表示を待ってから `screenshots/*.png` を更新するため、画面追加後も再現可能です。

```bash
npm run screenshots
```

## DB 設計概要

| Table | Purpose |
|---|---|
| `projects` | プロジェクトコード、期間、状態、予算 |
| `suppliers` | サプライヤー、連絡先、取引状態 |
| `purchase_orders` | Project / Supplier 関連、金額、納期、状態 |
| `project_cost_summaries` | 発注合計と残予算の集計 snapshot |
| `migration_jobs` | 移行実行単位と total / success / error 件数 |
| `migration_error_records` | 旧 record ID、エラー内容、masked payload |
| `app_users` | mock login 用 username / role |

`V1__create_tables.sql` が schema と制約、`V2__insert_seed_data.sql` が架空 seed data を提供します。JPA repository を通すことで parameter binding を利用し、SQL injection を避けます。

## セキュリティ上の考慮

- 実在する顧客・会社・案件・業務データを保存しない。
- 連絡先は予約ドメイン `example.invalid` だけを使用する。
- secret を commit せず、公開可能な `.env.example` のみ管理する。
- mock login / role は portfolio 確認専用で、本番認証として扱わない。
- request DTO に `@NotBlank`、`@Email`、`@Positive`、日付前後関係の validation を適用する。
- `GlobalExceptionHandler` で error format を統一し、stack trace や入力 payload を返さない。
- Spring Data JPA の parameter binding と DB constraint で SQL injection・不整合を抑止する。
- logging に password、token、未マスクの legacy payload を出力しない。
- CORS は local frontend origin に限定する。

## 設計・テスト文書

- [システム構成](docs/architecture.md)
- [技術・API・DB詳細設計](docs/technical-design.md)
- [API request / response sample](docs/api-samples.md)
- [DB sample queries](docs/sample-queries.sql)
- [ディレクトリ / ファイル構成](docs/project-structure.md)
- [環境構築](docs/setup.md)
- [リプレイス方針](docs/replacement-plan.md)
- [テスト計画](docs/test-plan.md)

## 今後の拡張

- OIDC / SAML による real authentication と RBAC
- 発注の多段階 approval workflow
- 見積書・納品書の file upload と malware scan
- audit log と操作履歴検索
- 本番 PostgreSQL migration、read replica、backup / restore 演習
- legacy system adapter、差分 / batch migration、reconciliation report
- 通知、納期 alert、予算超過予測
- CI/CD の image scan、SBOM、署名、環境別 deployment
- performance / load / accessibility / visual regression test

## 免責

この成果物は portfolio 用の技術 sample です。実運用では正式な要件定義、脅威分析、認証・認可、監査、可用性、データ移行 rehearsal、運用設計を別途実施してください。
