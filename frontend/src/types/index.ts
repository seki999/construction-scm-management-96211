export type Project = {
  id: number; projectCode: string; projectName: string; clientName: string;
  status: string; startDate: string; endDate: string; budgetAmount: number;
};

export type Supplier = {
  id: number; supplierCode: string; supplierName: string; contactEmail: string; status: string;
};

export type PurchaseOrder = {
  id: number; orderNumber: string; projectId: number; projectName: string; supplierId: number;
  supplierName: string; orderTitle: string; orderAmount: number; status: string;
  orderDate: string; deliveryDate: string;
};

export type MigrationJob = {
  id: number; jobName: string; status: string; startedAt: string; finishedAt: string;
  totalCount: number; successCount: number; errorCount: number;
};

export type MigrationError = {
  id: number; migrationJobId: number; sourceRecordId: string; errorMessage: string;
  rawPayload: string; createdAt: string;
};

