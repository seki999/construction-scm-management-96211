import { Route, Routes } from 'react-router-dom';
import { Layout } from '../components/Layout';
import { DashboardPage } from '../pages/DashboardPage';
import { MigrationResultPage } from '../pages/MigrationResultPage';
import { ProjectDetailPage } from '../pages/ProjectDetailPage';
import { ProjectsPage } from '../pages/ProjectsPage';
import { PurchaseOrderFormPage } from '../pages/PurchaseOrderFormPage';
import { PurchaseOrdersPage } from '../pages/PurchaseOrdersPage';
import { SuppliersPage } from '../pages/SuppliersPage';
import { TestStatusPage } from '../pages/TestStatusPage';

/** React Router に画面 URL を集約し、スクリーンショットの直接遷移も保証する。 */
export function AppRoutes() {
  return <Routes><Route element={<Layout />}>
    <Route path="/" element={<DashboardPage />} />
    <Route path="/projects" element={<ProjectsPage />} />
    <Route path="/projects/:projectId" element={<ProjectDetailPage />} />
    <Route path="/purchase-orders" element={<PurchaseOrdersPage />} />
    <Route path="/purchase-orders/new" element={<PurchaseOrderFormPage />} />
    <Route path="/purchase-orders/:orderId/edit" element={<PurchaseOrderFormPage />} />
    <Route path="/suppliers" element={<SuppliersPage />} />
    <Route path="/migration" element={<MigrationResultPage />} />
    <Route path="/test-status" element={<TestStatusPage />} />
  </Route></Routes>;
}

