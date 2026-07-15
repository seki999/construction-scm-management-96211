# テスト計画

## 1. 目的

要件定義に基づく設計から実装までを、service、API、DB、UI、migration、E2E の各境界で確認します。portfolio 上の見た目だけでなく、業務 rule と自動実行可能性を証明することが目的です。

## 2. Test levels

| Level | Tool | Scope | Success criteria |
|---|---|---|---|
| Backend unit | JUnit 5 / Mockito | Service rule、DTO mapping | repository から分離して pass |
| API | MockMvc | path、status、JSON contract | expected field / status |
| Repository / integration | Spring Boot / H2 / Flyway | schema、seed、relation、transaction | migration 適用後に query / save |
| Migration | JUnit 5 | transform、count、error persistence | total = success + error |
| Frontend component | Vitest / RTL | KPI、filter、migration view | user-visible behavior |
| E2E / screenshot | Playwright / Chromium | 主要 route と visual artifact | heading visible、PNG generated |
| Build | Gradle / Vite | production artifact | exit code 0 |

## 3. Backend unit policy

- `ProjectServiceTest`: request から Project 登録。
- `PurchaseOrderServiceTest`: related Project / Supplier 解決。
- `SupplierServiceTest`: Supplier DTO mapping。
- `MigrationServiceTest`: success/error counting と error save。

追加候補は duplicate code、date inversion、negative amount、not found です。

## 4. API test policy

- `ProjectControllerTest`
- `PurchaseOrderControllerTest`
- `SupplierControllerTest`
- `MigrationControllerTest`

`@WebMvcTest` で HTTP layer だけを起動し、service を `@MockitoBean` に置換します。今後は invalid body の 400、not found の 404、fieldErrors の内容を parameterized test で拡張します。

## 5. Integration / repository policy

`application-test.yml` は H2 の PostgreSQL compatibility mode を利用し、production と同じ Flyway V1 / V2 を実行します。

- Project と Purchase Order relation を query できる。
- migration job と error detail を transaction 内で保存できる。
- seed project を repository から検索できる。

H2 は高速な CI feedback 用です。本番 release 前には Testcontainers PostgreSQL を追加し、dialect 差を確認します。

## 6. Frontend component policy

- Dashboard: KPI と recent orders。
- Projects: text filter。
- Purchase Orders: status filter。
- Migration: counts と error record。

Testing Library は DOM structure ではなく role、label、visible text を優先します。利用者が観測する結果を test するためです。

## 7. E2E / screenshot policy

Playwright は次の5 route を 1440 × 1000 Chromium で開きます。

1. `/` → `dashboard.png`
2. `/projects` → `projects.png`
3. `/purchase-orders` → `purchase-orders.png`
4. `/migration` → `migration-result.png`
5. `/test-status` → `test-result.png`

各 route の固有 heading が visible になるまで待ち、full-page PNG を生成します。これにより空白画面や routing regression を検知できます。

## 8. Commands

```bash
# Backend unit / API / repository / integration / migration
cd backend && ./gradlew test

# Frontend component and production build
cd frontend && npm test && npm run build

# E2E / screenshot
cd .. && npm run screenshots
```

## 9. CI quality gate

- backend test failure → merge 不可。
- frontend test / build failure → merge 不可。
- screenshot route failure → merge 不可。
- PNG は Actions artifact として確認可能。

今後は branch protection、coverage threshold、dependency / container scan、accessibility、visual diff、performance budget を追加します。

## 10. Conclusion

現在の test set は主要 module の happy path、API contract、DB bootstrap、filter behavior、migration error、5画面 routing を対象にします。実案件へ適用する際は境界値、権限、同時更新、large data、failure recovery、PostgreSQL 実機、load test を risk-based に追加します。
