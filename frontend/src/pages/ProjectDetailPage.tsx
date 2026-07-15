import { Link, useParams } from 'react-router-dom';
import { orders, projects, suppliers } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';

/** プロジェクト基本情報、予算、関連発注、サプライヤーを一体表示する。 */
export function ProjectDetailPage() {
  const id = Number(useParams().projectId ?? 1); const project = projects.find((p) => p.id === id) ?? projects[0];
  const related = orders.filter((o) => o.projectId === project.id); const total = related.reduce((sum, o) => sum + o.orderAmount, 0);
  return <><Link className="back" to="/projects">← プロジェクト一覧</Link><PageHeader eyebrow={project.projectCode} title={project.projectName} description={`${project.clientName} / ${project.startDate} 〜 ${project.endDate}`} action={<button className="button">編集する</button>} />
    <section className="detail-grid"><article className="panel"><div className="panel-title"><h2>基本情報</h2><StatusBadge value={project.status} /></div><dl className="definition"><div><dt>プロジェクトコード</dt><dd>{project.projectCode}</dd></div><div><dt>管理事業者</dt><dd>{project.clientName}</dd></div><div><dt>開始日</dt><dd>{project.startDate}</dd></div><div><dt>完了予定日</dt><dd>{project.endDate}</dd></div></dl></article>
    <article className="panel cost-card"><p className="eyebrow">COST SUMMARY</p><h2>予算消化</h2><strong>¥{(total / 1000000).toFixed(1)}M</strong><small>総予算 ¥{(project.budgetAmount / 1000000).toFixed(0)}M</small><div className="progress large"><i style={{ width: `${Math.round(total / project.budgetAmount * 100)}%` }} /></div><div className="cost-split"><span>発注済 <b>{Math.round(total / project.budgetAmount * 100)}%</b></span><span>残予算 <b>¥{((project.budgetAmount - total) / 1000000).toFixed(1)}M</b></span></div></article></section>
    <section className="panel"><div className="panel-title"><h2>関連する発注</h2><Link to="/purchase-orders">すべて見る →</Link></div><table><thead><tr><th>番号</th><th>内容</th><th>サプライヤー</th><th>金額</th><th>状態</th></tr></thead><tbody>{related.map((o) => <tr key={o.id}><td className="code">{o.orderNumber}</td><td>{o.orderTitle}</td><td>{o.supplierName}</td><td className="amount">¥{o.orderAmount.toLocaleString()}</td><td><StatusBadge value={o.status} /></td></tr>)}</tbody></table></section>
    <section className="supplier-cards">{suppliers.slice(0, 2).map((s) => <article className="panel" key={s.id}><span className="supplier-avatar">{s.supplierCode.slice(-2)}</span><div><strong>{s.supplierName}</strong><small>{s.contactEmail}</small></div><StatusBadge value={s.status} /></article>)}</section>
  </>;
}

