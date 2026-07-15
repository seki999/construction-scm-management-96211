# API request / response sample

実行時の完全な schema は Swagger UI (`/swagger-ui.html`) で確認できます。以下は主要 contract の中立 sample です。

## Health / Dashboard

`GET /api/health`

```json
{"status":"UP","application":"construction-scm-management-96211","checkedAt":"2026-07-15T21:40:00"}
```

`GET /api/dashboard`

```json
{"projectCount":4,"purchaseOrderCount":18,"monthlyOrderAmount":166900000,"migratedRecordCount":1238,"recentOrders":[],"apiStatus":"UP","databaseStatus":"CONNECTED"}
```

## Project

`GET /api/projects` は次の object の array、`GET /api/projects/1` は object を返します。

```json
{"id":1,"projectCode":"PJ-2026-001","projectName":"中央エリア物流拠点整備","clientName":"架空建設事業者A","status":"進行中","startDate":"2026-01-15","endDate":"2026-12-20","budgetAmount":480000000}
```

`POST /api/projects` / `PUT /api/projects/1` request:

```json
{"projectCode":"PJ-2026-010","projectName":"南地区施設更新","clientName":"架空建設事業者E","status":"計画中","startDate":"2026-09-01","endDate":"2027-05-31","budgetAmount":120000000}
```

`GET /api/projects/1/summary`:

```json
{"projectId":1,"budgetAmount":480000000,"totalOrderAmount":111200000,"remainingBudget":368800000}
```

`GET /api/projects/1/purchase-orders` は Purchase Order response の array を返します。

## Purchase Order

`POST /api/purchase-orders` / `PUT /api/purchase-orders/1` request:

```json
{"orderNumber":"PO-260710","projectId":1,"supplierId":2,"orderTitle":"内装設備資材","orderAmount":18500000,"status":"申請中","orderDate":"2026-07-15","deliveryDate":"2026-09-01"}
```

`GET /api/purchase-orders` は次の object の array、`GET /api/purchase-orders/1` は object を返します。

```json
{"id":1,"orderNumber":"PO-260701","projectId":1,"projectName":"中央エリア物流拠点整備","supplierId":1,"supplierName":"架空資材サプライA","orderTitle":"基礎工事向け資材一式","orderAmount":68400000,"status":"承認済","orderDate":"2026-07-01","deliveryDate":"2026-08-20"}
```

## Supplier

`POST /api/suppliers` request:

```json
{"supplierCode":"SP-010","supplierName":"南都建材ネットワーク","contactEmail":"contact@example.invalid","status":"審査中"}
```

`GET /api/suppliers` は次の object の array、`GET /api/suppliers/1` は object を返します。

```json
{"id":1,"supplierCode":"SP-001","supplierName":"架空資材サプライA","contactEmail":"contact@example.invalid","status":"取引中"}
```

## Migration

`POST /api/migration/import` request:

```json
{"jobName":"旧SCM差分移行","records":[{"sourceRecordId":"LEGACY-PJ-100","recordType":"project","payload":"{masked:true}","valid":true},{"sourceRecordId":"LEGACY-PO-200","recordType":"purchaseOrder","payload":"{masked:true}","valid":false}]}
```

response / `GET /api/migration/results` item:

```json
{"id":2,"jobName":"旧SCM差分移行","status":"完了（一部エラー）","startedAt":"2026-07-15T21:40:00","finishedAt":"2026-07-15T21:40:00","totalCount":2,"successCount":1,"errorCount":1}
```

`GET /api/migration/errors` item:

```json
{"id":3,"migrationJobId":2,"sourceRecordId":"LEGACY-PO-200","errorMessage":"必須項目または参照整合性の検証に失敗しました","rawPayload":"{masked:true}","createdAt":"2026-07-15T21:40:00"}
```

## Validation error

```json
{"code":"VALIDATION_ERROR","message":"入力内容を確認してください","timestamp":"2026-07-15T21:40:00","fieldErrors":{"orderAmount":"0 より大きい値にしてください"}}
```
