import { useEffect, useMemo, useState } from 'react';
import { Link } from 'react-router-dom';
import { api, withFallback } from '../api/client';
import { orders as fallback, projects, suppliers } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';
import type { PurchaseOrder } from '../types';

/** 発注をプロジェクト・サプライヤー・状態で絞り込む業務一覧。 */
export function PurchaseOrdersPage() {
  const [orders, setOrders] = useState<PurchaseOrder[]>(fallback); const [project, setProject] = useState(''); const [supplier, setSupplier] = useState(''); const [status, setStatus] = useState('');
  useEffect(() => { void withFallback(api<PurchaseOrder[]>('/purchase-orders'), fallback).then(setOrders); }, []);
  const visible = useMemo(() => orders.filter((o) => (!project || String(o.projectId) === project) && (!supplier || String(o.supplierId) === supplier) && (!status || o.status === status)), [orders, project, supplier, status]);
  return <><PageHeader eyebrow="PROCUREMENT CONTROL" title="発注管理" description="発注申請から納品までの状態と金額を一元管理します。" action={<Link className="button button--primary" to="/purchase-orders/new">＋ 発注を登録</Link>} />
    <section className="order-stats"><article><small>今月の発注</small><strong>¥166.9M</strong><span>5件</span></article><article><small>承認待ち</small><strong>3</strong><span>¥47.8M</span></article><article><small>納品待ち</small><strong>6</strong><span>期限内</span></article><article><small>納期注意</small><strong>1</strong><span className="danger-text">確認が必要</span></article></section>
    <section className="panel"><div className="filters"><select aria-label="プロジェクト" value={project} onChange={(e) => setProject(e.target.value)}><option value="">全プロジェクト</option>{projects.map((p) => <option value={p.id} key={p.id}>{p.projectName}</option>)}</select><select aria-label="サプライヤー" value={supplier} onChange={(e) => setSupplier(e.target.value)}><option value="">全サプライヤー</option>{suppliers.map((s) => <option value={s.id} key={s.id}>{s.supplierName}</option>)}</select><select aria-label="発注状態" value={status} onChange={(e) => setStatus(e.target.value)}><option value="">全ステータス</option><option>承認済</option><option>申請中</option><option>納品待ち</option><option>納品済</option></select><span>{visible.length} / {orders.length} 件</span></div>
      <div className="table-wrap"><table><thead><tr><th>発注番号 / 発注内容</th><th>プロジェクト</th><th>サプライヤー</th><th>発注日 / 納期</th><th>金額</th><th>状態</th><th /></tr></thead><tbody>{visible.map((o) => <tr key={o.id}><td><strong>{o.orderTitle}</strong><small className="code">{o.orderNumber}</small></td><td>{o.projectName}</td><td>{o.supplierName}</td><td>{o.orderDate}<small>納期 {o.deliveryDate}</small></td><td className="amount">¥{o.orderAmount.toLocaleString()}</td><td><StatusBadge value={o.status} /></td><td><Link to={`/purchase-orders/${o.id}/edit`}>編集</Link></td></tr>)}</tbody></table></div>
    </section></>;
}

