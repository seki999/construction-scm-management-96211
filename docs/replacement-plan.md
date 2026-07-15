# 現行システムからのリプレイス方針

## 1. 目的

現行 SCM の停止時間とデータ欠損リスクを抑えながら、新システム形式へ段階的に移行するための方針を示します。本 sample は外部 system と接続せず、取込・変換・検証・結果確認の制御構造だけを mock 実装します。

## 2. 基本方針

- 現行 system を source of truth とする期間を明確にする。
- 全件 rehearsal、差分 rehearsal、本番移行の順に同じ mapping を実行する。
- source record ID と migration job ID を保持し、追跡可能にする。
- 件数、key、金額合計、参照整合性を機械照合する。
- 未マスクの source payload を application log に出さない。
- error record は修正・再取込対象として正常 record と分離する。

## 3. Migration phases

```mermaid
flowchart LR
    A["1. 旧データ抽出"] --> B["2. Staging 取込"]
    B --> C["3. Mapping / 変換"]
    C --> D["4. Validation"]
    D -->|"正常"| E["5. 新形式登録"]
    D -->|"異常"| F["Error queue"]
    E --> G["6. Reconciliation"]
    F --> H["修正 / 再取込"] --> C
    G --> I["Cutover judgment"]
```

### 旧データ取込

本番では read-only extract、record count、checksum、抽出時刻を manifest に残します。sample は `MigrationImportRequest.records` を staging input とみなします。

### データ変換

code mapping、date / amount normalization、status mapping、文字 code、master reference を versioned definition にします。sample の `LegacyRecordTransformer` は trim / whitespace normalize のみです。

### データ検証

- 必須項目、length、format
- Project / Supplier reference
- start/end、order/delivery の前後関係
- source / target count
- Project 単位の budget / order amount aggregate
- unique key、duplicate、orphan

sample は `valid` flag で判定結果を再現し、失敗 record を `migration_error_records` に格納します。

### 新形式登録

job と error detail は同一 transaction で記録します。本番では chunk transaction、checkpoint、idempotency key、retry limit を追加します。

### 移行結果確認

`migration_jobs` の `total_count = success_count + error_count` を確認し、error 0 または合意 threshold 以下を cutover 条件にします。画面では flow、success rate、validation item、error record を同時表示します。

## 4. Rollback 方針

1. Cutover 前は新システムを read-only とし、現行への書込みを継続する。
2. Freeze window の開始時刻と判断期限を定義する。
3. 移行失敗時は target schema / batch ID 単位で投入分を無効化する。
4. 現行 system の書込みを再開し、利用者へ rollback を通知する。
5. error cause、件数、対応、再 rehearsal 条件を記録する。

sample は destructive rollback endpoint を提供しません。GitHub 公開用 API から一括削除を実行可能にしないためです。

## 5. Risks and controls

| Risk | Control |
|---|---|
| source format drift | schema version と contract test |
| master reference missing | master preload、orphan report |
| duplicate import | source ID + job / idempotency key |
| amount rounding | NUMERIC scale と aggregate reconciliation |
| long downtime | rehearsal、delta migration、freeze 最小化 |
| sensitive data exposure | masking、access control、payload logging 禁止 |
| partial registration | transaction / chunk checkpoint |
| rollback deadline overrun | decision owner と時刻を runbook に固定 |

## 6. Sample scope / non-scope

実装済み:

- mock input、normalization、success/error 件数、job 保存、error 保存、REST results、UI reconciliation、unit / integration test。

未実装:

- 実 legacy connector、large file / batch、parallelism、resume、checksum、差分同期、実データ masking、production cutover / rollback command。

## 7. 確認手順

1. `POST /api/migration/import` へ valid / invalid record を送る。
2. response の total / success / error を照合する。
3. `GET /api/migration/results` で job を確認する。
4. `GET /api/migration/errors` で source record ID と reason を確認する。
5. React `/migration` で件数、validation、error table を確認する。
6. `MigrationServiceTest` と `MigrationImportIntegrationTest` を実行する。

