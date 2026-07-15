# プロジェクト構造

## 全体ツリー

```text
construction-scm-management-96211/
├─ .github/workflows/ci.yml
├─ backend/
│  ├─ build.gradle.kts / settings.gradle.kts
│  ├─ gradlew / gradlew.bat / gradle/wrapper/
│  ├─ Dockerfile
│  └─ src/
│     ├─ main/java/com/example/constructionscm/
│     │  ├─ config/ controller/ service/ repository/
│     │  ├─ domain/ dto/ exception/ migration/ util/
│     │  └─ ConstructionScmApplication.java
│     ├─ main/resources/db/migration/
│     └─ test/java/com/example/constructionscm/
├─ frontend/
│  ├─ package.json / vite.config.ts / Dockerfile / nginx.conf
│  └─ src/
│     ├─ api/ components/ pages/ routes/ styles/ tests/ types/
│     ├─ App.tsx
│     └─ main.tsx
├─ docs/
├─ e2e/
├─ screenshots/
├─ scripts/
├─ .env.example / .gitignore
├─ docker-compose.yml
├─ package.json
└─ README.md
```

## Root files

| Path | Purpose |
|---|---|
| `README.md` | GitHub の入口。要件対応、実行、テスト、画像、security |
| `.env.example` | commit 可能な環境変数の形式例 |
| `.gitignore` | secret、dependency、build、test artifact を除外 |
| `docker-compose.yml` | PostgreSQL → backend → frontend の healthcheck 起動 |
| `package.json` | repository root から E2E / screenshots を実行 |

## Backend

`ConstructionScmApplication` が component scan の root です。package は責務で分割し、controller から repository を直接呼ばないようにしています。

- `config`: CORS と mock role interceptor。
- `controller`: request mapping、`@Valid`、HTTP status。
- `service`: transaction、date validation、relation resolution、aggregation。
- `repository`: Spring Data JPA interface と集計 query。
- `domain`: JPA entity。更新 method 内で timestamp を揃える。
- `dto/ScmDtos`: request / response record。
- `exception`: not found、validation、business rule の統一 response。
- `migration`: legacy mapping を通常業務 service から分離。
- `util`: date range など副作用のない共通 rule。
- `resources/db/migration`: V1 schema、V2 架空 seed data。
- `test`: service、controller、repository、migration、integration の目的別 package。

## Frontend

- `main.tsx`: `BrowserRouter` と React root。
- `App.tsx`: route component の入口。
- `routes/AppRoutes.tsx`: 8画面の route 定義。
- `pages`: API と画面 state を持つ業務 page。
- `components`: navigation、header、badge の再利用部品。
- `api/client.ts`: base URL、header、HTTP error。
- `api/mockData.ts`: API 停止時の読み取り表示と screenshot 用中立データ。
- `types`: Project / Supplier / PurchaseOrder / Migration の API 型。
- `styles/global.css`: dashboard 向け responsive layout と visual tokens。
- `tests`: React Testing Library による4 page の component test。
- `nginx.conf`: SPA deep link を `index.html` に戻す。

## Docs

- `architecture.md`: 基本設計相当の構成、data flow、mock auth。
- `technical-design.md`: API / DB / component / error / logging / test の詳細。
- `project-structure.md`: 本書。
- `setup.md`: environment、local、Docker、troubleshooting。
- `replacement-plan.md`: migration strategy、rollback、risk。
- `test-plan.md`: test level、coverage、実行方法、拡張。

## Screenshots / E2E

`e2e/playwright.config.ts` が Vite server と Chromium viewport を固定し、`screenshot.spec.ts` が5 route の heading を待って `screenshots/` へ保存します。画像の対応表は `screenshots/README.md` にあります。

## Scripts / CI

`scripts/run-local.sh` は DB 起動後の backend / frontend command を案内します。`scripts/generate-screenshots.sh` は npm dependency と Chromium を準備して撮影します。GitHub Actions は OS 依存の shell script に寄せず、各 command を明示します。
