# システム構成設計

## 1. 目的と前提

建設業向け SCM 管理に必要な Project、Purchase Order、Supplier を一つの業務境界として扱い、現行システムからの replacement を段階的に検証できる構成を示します。本書は基本設計相当の構成・責務・データフローを説明します。

- 実在企業・実案件のデータは使用しない。
- frontend は React SPA、backend は Spring Boot REST API とする。
- DB と認証は案件中に明記されていない。portfolio sample の再現性のため PostgreSQL と mock login を追加する。
- migration は外部 legacy system と接続せず、マスキング済み入力の mock とする。

## 2. 全体構成

```mermaid
flowchart TB
    subgraph Client["Client layer"]
      USER["User / Operator"] --> LOGIN["Mock login / role selector"]
      LOGIN --> SPA["React SPA / React Router"]
    end
    subgraph API["Application layer / Spring Boot"]
      CTRL["REST Controllers"]
      PS["Project Service"]
      POS["Purchase Order Service"]
      SS["Supplier Service"]
      DS["Dashboard Service"]
      MS["Migration Service"]
      EH["Validation / Error Handler"]
      CTRL --> PS & POS & SS & DS & MS
      EH -.-> CTRL
    end
    subgraph Data["Data layer"]
      JPA["Spring Data JPA"] --> PG[("PostgreSQL")]
      FW["Flyway"] --> PG
    end
    SPA -->|"REST / JSON + X-Mock-Role"| CTRL
    PS & POS & SS & DS & MS --> JPA
    LEGACY["Masked legacy records"] --> MS
    CI["JUnit / Vitest / Playwright / GitHub Actions"] --> Client & API & Data
```

## 3. Frontend architecture

- `routes/`: URL と page の対応を一元管理する。
- `pages/`: 業務単位の container。API 取得、filter、form state を管理する。
- `components/`: Layout、PageHeader、StatusBadge など画面横断 UI。
- `api/`: base URL、mock role header、非 2xx 処理、表示用 fallback。
- `types/`: API response の TypeScript 型。
- `styles/`: 業務画面で一貫する visual token と layout。

URL を状態の一部として扱うため、一覧から詳細への遷移だけでなく screenshot / E2E の直接アクセスも再現できます。API が未起動の場合は「読み取り画面の設計確認」に限定して中立 fallback data を表示します。登録更新の成立確認は必ず backend 起動時に行います。

## 4. Backend architecture

```mermaid
flowchart LR
    REQ["HTTP Request"] --> C["controller"]
    C -->|"@Valid DTO"| S["service / transaction"]
    S --> R["repository"]
    R --> E["domain entity"]
    E --> DB[("PostgreSQL")]
    S --> D["response DTO"]
    D --> RES["HTTP Response"]
    X["exception"] -.-> H["GlobalExceptionHandler"]
    H --> RES
```

- controller: HTTP method / path / status code / DTO validation。
- service: 期間整合、関連 entity 解決、集計、transaction boundary。
- repository: JPA による query と parameter binding。
- domain: table mapping と更新時の invariant。
- dto: 外部 API 契約。Entity の lazy relation を直接 serialize しない。
- migration: legacy record の正規化。実案件固有 mapping から分離する。
- exception: 404 / validation / business rule error の統一。
- util: 日付範囲など複数 module の純粋 validation。

## 5. Module responsibilities

### Project

SCM の集約軸です。コード、名称、架空の管理事業者、状態、期間、予算を保持します。`GET /api/projects/{id}/summary` は発注合計を都度集計し、予算と残額を返します。

### Purchase Order

Project と Supplier の外部キーを持ち、タイトル、金額、申請 / 承認 / 納品状態、発注日、納期を管理します。登録時は関連先の存在と日付の前後関係を service で検証します。

### Supplier

サプライヤーコード、名称、連絡先、取引状態を保持します。連絡先は `example.invalid` のみを seed に使用します。

### Migration mock

取込 job を作成し、各 record を transformer で正規化します。検証済み record は成功件数、失敗 record は error 件数と error table に反映します。raw payload はマスキング済み値を前提とします。

## 6. Data flow

### 通常参照

```mermaid
sequenceDiagram
    actor O as Operator
    participant SPA as React SPA
    participant API as Spring Boot API
    participant JPA as Repository
    participant DB as PostgreSQL
    O->>SPA: filter / detail selection
    SPA->>API: GET /api/projects/{id}
    API->>JPA: findById
    JPA->>DB: parameterized SELECT
    DB-->>JPA: row
    JPA-->>API: Entity
    API-->>SPA: Response DTO / JSON
    SPA-->>O: status / cost / orders
```

### Migration

```mermaid
sequenceDiagram
    actor O as Operator
    participant SPA as React SPA
    participant MS as Migration Service
    participant TF as Transformer
    participant DB as PostgreSQL
    O->>SPA: import execution
    SPA->>MS: POST /api/migration/import
    loop each masked record
      MS->>TF: normalize
      TF-->>MS: transformed payload
      MS->>MS: required/reference validation mock
    end
    MS->>DB: job + error records in one transaction
    MS-->>SPA: total / success / error
    SPA->>MS: GET results / errors
    MS-->>SPA: reconciliation view
```

## 7. Authentication flow

認証方式は案件中に明記されていません。本 sample は本番認証を推測せず、`X-Mock-Role` header の簡易 mock login として実装しています。

1. SPA は確認用 role `OPERATOR` を request header に設定する。
2. `MockRoleInterceptor` は値を読み、`X-Effective-Mock-Role` を response に返す。
3. 値がない場合は `OPERATOR` とする。
4. password、session、token、認可判断は実装しない。

本番化では IdP、OIDC / SAML、short-lived token、RBAC、監査ログを採用し、mock interceptor を削除します。

## 8. Quality / CI flow

GitHub Actions は backend、frontend、screenshots の3 job を独立実行します。backend は H2 PostgreSQL compatibility mode に Flyway を適用し、frontend は component test と production build、screenshots は Chromium で5 route を検証します。

