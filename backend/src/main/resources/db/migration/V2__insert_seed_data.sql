-- すべて架空の中立データ。実顧客・実案件を示す値は含めない。
INSERT INTO projects (project_code, project_name, client_name, status, start_date, end_date, budget_amount) VALUES
('PJ-2026-001', '中央エリア物流拠点整備', '架空建設事業者A', '進行中', '2026-01-15', '2026-12-20', 480000000),
('PJ-2026-002', '北地区オフィス改修', '架空建設事業者B', '計画中', '2026-04-01', '2027-02-28', 260000000),
('PJ-2025-014', '資材センター更新', '架空建設事業者C', '完了', '2025-05-10', '2026-03-31', 175000000);

INSERT INTO suppliers (supplier_code, supplier_name, contact_email, status) VALUES
('SP-001', '架空資材サプライA', 'contact@example.invalid', '取引中'),
('SP-002', '架空設備サプライB', 'sales@example.invalid', '取引中'),
('SP-003', '架空安全機材C', 'office@example.invalid', '審査中');

INSERT INTO purchase_orders (order_number, project_id, supplier_id, order_title, order_amount, status, order_date, delivery_date) VALUES
('PO-260701', 1, 1, '基礎工事向け資材一式', 68400000, '承認済', '2026-07-01', '2026-08-20'),
('PO-260702', 1, 2, '空調設備機器', 42800000, '納品待ち', '2026-07-03', '2026-09-10'),
('PO-260703', 2, 3, '安全設備・標識一式', 12600000, '申請中', '2026-07-08', '2026-08-05'),
('PO-260704', 3, 1, '保守用交換資材', 7900000, '納品済', '2026-07-10', '2026-07-18');

INSERT INTO project_cost_summaries (project_id, total_order_amount, remaining_budget) VALUES
(1, 111200000, 368800000), (2, 12600000, 247400000), (3, 7900000, 167100000);

INSERT INTO migration_jobs (job_name, status, started_at, finished_at, total_count, success_count, error_count) VALUES
('旧SCMプロジェクト初期移行', '完了（一部エラー）', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1250, 1238, 12);

INSERT INTO migration_error_records (migration_job_id, source_record_id, error_message, raw_payload) VALUES
(1, 'LEGACY-PJ-0088', '終了日が開始日より前です', '{"recordType":"project","masked":true}'),
(1, 'LEGACY-PO-0421', '参照先サプライヤーが存在しません', '{"recordType":"purchaseOrder","masked":true}');

INSERT INTO app_users (username, role) VALUES ('portfolio.operator', 'OPERATOR'), ('portfolio.viewer', 'VIEWER');
