import type { MigrationError, MigrationJob, Project, PurchaseOrder, Supplier } from '../types';

// API 未起動でも UI の設計意図とスクリーンショットを確認できる中立データ。
export const projects: Project[] = [
  { id: 1, projectCode: 'PJ-2026-001', projectName: '中央エリア物流拠点整備', clientName: '架空建設事業者A', status: '進行中', startDate: '2026-01-15', endDate: '2026-12-20', budgetAmount: 480000000 },
  { id: 2, projectCode: 'PJ-2026-002', projectName: '北地区オフィス改修', clientName: '架空建設事業者B', status: '計画中', startDate: '2026-04-01', endDate: '2027-02-28', budgetAmount: 260000000 },
  { id: 3, projectCode: 'PJ-2025-014', projectName: '資材センター更新', clientName: '架空建設事業者C', status: '完了', startDate: '2025-05-10', endDate: '2026-03-31', budgetAmount: 175000000 },
  { id: 4, projectCode: 'PJ-2026-006', projectName: '湾岸エリア設備更新', clientName: '架空建設事業者D', status: '進行中', startDate: '2026-06-01', endDate: '2027-03-15', budgetAmount: 325000000 },
];

export const suppliers: Supplier[] = [
  { id: 1, supplierCode: 'SP-001', supplierName: '架空資材サプライA', contactEmail: 'contact@example.invalid', status: '取引中' },
  { id: 2, supplierCode: 'SP-002', supplierName: '架空設備サプライB', contactEmail: 'sales@example.invalid', status: '取引中' },
  { id: 3, supplierCode: 'SP-003', supplierName: '架空安全機材C', contactEmail: 'office@example.invalid', status: '審査中' },
];

export const orders: PurchaseOrder[] = [
  { id: 1, orderNumber: 'PO-260701', projectId: 1, projectName: projects[0].projectName, supplierId: 1, supplierName: suppliers[0].supplierName, orderTitle: '基礎工事向け資材一式', orderAmount: 68400000, status: '承認済', orderDate: '2026-07-01', deliveryDate: '2026-08-20' },
  { id: 2, orderNumber: 'PO-260702', projectId: 1, projectName: projects[0].projectName, supplierId: 2, supplierName: suppliers[1].supplierName, orderTitle: '空調設備機器', orderAmount: 42800000, status: '納品待ち', orderDate: '2026-07-03', deliveryDate: '2026-09-10' },
  { id: 3, orderNumber: 'PO-260703', projectId: 2, projectName: projects[1].projectName, supplierId: 3, supplierName: suppliers[2].supplierName, orderTitle: '安全設備・標識一式', orderAmount: 12600000, status: '申請中', orderDate: '2026-07-08', deliveryDate: '2026-08-05' },
  { id: 4, orderNumber: 'PO-260704', projectId: 3, projectName: projects[2].projectName, supplierId: 1, supplierName: suppliers[0].supplierName, orderTitle: '保守用交換資材', orderAmount: 7900000, status: '納品済', orderDate: '2026-07-10', deliveryDate: '2026-07-18' },
  { id: 5, orderNumber: 'PO-260705', projectId: 4, projectName: projects[3].projectName, supplierId: 2, supplierName: suppliers[1].supplierName, orderTitle: '電気設備制御盤', orderAmount: 35200000, status: '承認待ち', orderDate: '2026-07-12', deliveryDate: '2026-10-01' },
];

export const migrationJobs: MigrationJob[] = [
  { id: 1, jobName: '旧SCMプロジェクト初期移行', status: '完了（一部エラー）', startedAt: '2026-07-15T09:12:00', finishedAt: '2026-07-15T09:18:42', totalCount: 1250, successCount: 1238, errorCount: 12 },
];

export const migrationErrors: MigrationError[] = [
  { id: 1, migrationJobId: 1, sourceRecordId: 'LEGACY-PJ-0088', errorMessage: '終了日が開始日より前です', rawPayload: '{"masked":true}', createdAt: '2026-07-15T09:17:12' },
  { id: 2, migrationJobId: 1, sourceRecordId: 'LEGACY-PO-0421', errorMessage: '参照先サプライヤーが存在しません', rawPayload: '{"masked":true}', createdAt: '2026-07-15T09:17:34' },
];
