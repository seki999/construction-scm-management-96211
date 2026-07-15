import { orders, suppliers } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';

/** サプライヤーの取引状態と関連発注実績を表示する。 */
export function SuppliersPage() {
  return <><PageHeader eyebrow="SUPPLIER NETWORK" title="サプライヤー管理" description="取引先情報と発注実績を中立データで確認します。" action={<button className="button button--primary">＋ サプライヤー登録</button>} />
    <section className="supplier-grid">{suppliers.map((s) => { const related = orders.filter((o) => o.supplierId === s.id); return <article className="panel supplier-detail" key={s.id}><div className="supplier-card-head"><span className="supplier-avatar large">{s.supplierCode.slice(-2)}</span><div><p className="code">{s.supplierCode}</p><h2>{s.supplierName}</h2></div><StatusBadge value={s.status} /></div><p>{s.contactEmail}</p><div className="supplier-metrics"><span>関連発注 <strong>{related.length}件</strong></span><span>累計金額 <strong>¥{(related.reduce((sum, o) => sum + o.orderAmount, 0) / 1000000).toFixed(1)}M</strong></span></div><button className="text-button">詳細・関連発注を見る →</button></article>; })}</section>
  </>;
}

