-- プロジェクト別の発注額と残予算を確認する sample query。
SELECT
    p.project_code,
    p.project_name,
    p.budget_amount,
    COALESCE(SUM(po.order_amount), 0) AS total_order_amount,
    p.budget_amount - COALESCE(SUM(po.order_amount), 0) AS remaining_budget
FROM projects p
LEFT JOIN purchase_orders po ON po.project_id = p.id
GROUP BY p.id, p.project_code, p.project_name, p.budget_amount
ORDER BY p.project_code;

-- 発注状態別の件数・金額を確認する sample query。
SELECT status, COUNT(*) AS order_count, SUM(order_amount) AS total_amount
FROM purchase_orders
GROUP BY status
ORDER BY status;

-- 直近の移行ジョブとエラー明細を追跡する sample query。
SELECT j.id, j.job_name, j.status, j.total_count, j.success_count, j.error_count,
       e.source_record_id, e.error_message
FROM migration_jobs j
LEFT JOIN migration_error_records e ON e.migration_job_id = j.id
ORDER BY j.started_at DESC, e.id;

