# 技術詳細設計

## 1. 技術構成

Java 21 / Spring Boot 4 の layered architecture と、React 19 / TypeScript / Vite の SPA を REST JSON で接続します。PostgreSQL、Docker、GitHub Actions、Swagger、Flyway、Playwright、mock login は案件明記ではなく sample 完整性のための追加です。

## 2. Backend module design

| Package | Responsibility | 主な class |
|---|---|---|
| `controller` | endpoint、status、request validation | `ProjectController` ほか |
| `service` | transaction、業務 rule、集計 | `ProjectService` ほか |
| `repository` | JPA query | `PurchaseOrderRepository` ほか |
| `domain` | DB mapping と entity update | `Project`, `PurchaseOrder` ほか |
| `dto` | request / response contract | `ScmDtos` |
| `config` | CORS、mock role | `WebConfig` |
| `exception` | error response | `GlobalExceptionHandler` |
| `migration` | legacy data normalization | `LegacyRecordTransformer` |
| `util` | shared pure validation | `DateRangeValidator` |

Service は読み取りを `@Transactional(readOnly = true)`、更新 method だけ `@Transactional` とします。Entity を controller から返さず、DTO へ変換して lazy-loading と schema coupling を避けます。

## 3. DB design

```mermaid
erDiagram
    PROJECTS ||--o{ PURCHASE_ORDERS : has
    SUPPLIERS ||--o{ PURCHASE_ORDERS : receives
    PROJECTS ||--|| PROJECT_COST_SUMMARIES : summarizes
    MIGRATION_JOBS ||--o{ MIGRATION_ERROR_RECORDS : records
    PROJECTS {
      bigint id PK
      varchar project_code UK
      numeric budget_amount
      date start_date
      date end_date
      varchar status
    }
    PURCHASE_ORDERS {
      bigint id PK
      bigint project_id FK
      bigint supplier_id FK
      numeric order_amount
      date delivery_date
      varchar status
    }
    SUPPLIERS {
      bigint id PK
      varchar supplier_code UK
      varchar contact_email
      varchar status
    }
    MIGRATION_JOBS {
      bigint id PK
      integer total_count
      integer success_count
      integer error_count
      varchar status
    }
```

### Constraints

- code / order number / username は unique。
- amount は `NUMERIC(15,2)`、budget は0以上、order amount は0より大きい。
- Purchase Order は Project / Supplier を foreign key で参照する。
- migration error は job 削除に自動追従させず、監査データを意図せず失わない。
- `created_at` / `updated_at` を保持し、UTC として JDBC を構成する。

`project_cost_summaries` は batch / materialized aggregation を想定した snapshot table です。現在の API summary は差分不整合を避けるため `purchase_orders` を都度集計します。

## 4. API design

全 endpoint の prefix は `/api`。Content-Type は JSON。登録成功は `201 Created`、参照・更新成功は `200 OK`。

| Resource | Read | Write | Validation |
|---|---|---|---|
| Project | list / detail / summary / orders | create / update | code、name、date range、budget |
| Purchase Order | list / detail | create / update | related IDs、amount、order/delivery date |
| Supplier | list / detail | create | code、name、email、status |
| Migration | results / errors | import | job name、non-empty records、record fields |

### Error response

```json
{
  "code": "VALIDATION_ERROR",
  "message": "入力内容を確認してください",
  "timestamp": "2026-07-15T21:00:00",
  "fieldErrors": { "orderAmount": "0 より大きい値にしてください" }
}
```

`404 NOT_FOUND`、`400 VALIDATION_ERROR`、`400 BUSINESS_RULE_ERROR` を区別します。stack trace、SQL、未マスク payload は response に含めません。

## 5. Frontend component design

| Component / page | State / responsibility |
|---|---|
| `Layout` | navigation、active route、mock operator 表示 |
| `PageHeader` | eyebrow、title、description、primary action |
| `StatusBadge` | status 文字と tone。色だけに依存しない |
| `DashboardPage` | KPI、recent orders、system health |
| `ProjectsPage` | query / status filter、detail link |
| `ProjectDetailPage` | route param、budget aggregation、related entities |
| `PurchaseOrdersPage` | project / supplier / status filter |
| `PurchaseOrderFormPage` | create/edit 共通 form、HTML validation |
| `MigrationResultPage` | import action、reconciliation、errors |
| `TestStatusPage` | test suite と runtime status の表示 |

API client は `VITE_API_BASE_URL` と `X-Mock-Role` を一か所で設定します。非 2xx は例外化します。読み取り画面は backend 停止時のみ中立 fallback を使い、portfolio の UI 確認を可能にします。

## 6. Replacement / migration design

処理段階は import、transform、validate、register、reconcile の5段階です。

- Import: job name と record list を受ける。
- Transform: trim と whitespace 正規化を行う mock。
- Validate: `valid` flag で業務検証結果を模擬する。
- Register: job と error records を同一 transaction で保存する。
- Reconcile: total = success + error を response と画面で確認する。

実案件では staging schema、mapping definition、reference master preload、checksum、restart marker、idempotency key を追加します。

## 7. Validation design

- Jakarta Validation: null、blank、length、email、positive。
- Service rule: start/end、order/delivery の順序、関連 entity の存在。
- DB constraint: unique、foreign key、check constraint。
- Frontend: required、type number/date、select required。

同じ rule を複数層に置く場合も目的を分けます。Frontend は早い feedback、API は信頼境界、DB は最終整合性です。

## 8. Logging / security

- request body と migration raw payload を通常 log に出さない。
- error は code、endpoint、correlation ID（将来追加）を中心にする。
- password / token / contact detail を log attribute にしない。
- repository の parameterized query を使い、文字列連結 SQL を避ける。
- mock role は認可を提供しないため本番 profile で有効化しない設計へ拡張する。

## 9. Test design

- Unit: Mockito で service と repository 境界を分離。
- API: `@WebMvcTest` + MockMvc で JSON contract。
- Integration: Spring context、H2、Flyway、JPA relation。
- Migration: success/error counting と error persistence。
- Component: filter と主要表示。
- E2E: route heading と full page screenshot。

