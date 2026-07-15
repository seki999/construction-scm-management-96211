import { useEffect, useMemo, useState } from 'react';
import { Link } from 'react-router-dom';
import { api, withFallback } from '../api/client';
import { projects as fallback } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';
import type { Project } from '../types';

/** プロジェクトを検索・状態絞り込みし、詳細へ遷移する一覧画面。 */
export function ProjectsPage() {
  const [projects, setProjects] = useState<Project[]>(fallback);
  const [query, setQuery] = useState(''); const [status, setStatus] = useState('すべて');
  useEffect(() => { void withFallback(api<Project[]>('/projects'), fallback).then(setProjects); }, []);
  const visible = useMemo(() => projects.filter((p) => (status === 'すべて' || p.status === status) && `${p.projectCode}${p.projectName}${p.clientName}`.includes(query)), [projects, query, status]);
  return <>
    <PageHeader eyebrow="PROJECT PORTFOLIO" title="プロジェクト管理" description="予算・期間・発注状況をプロジェクト単位で管理します。" action={<button className="button button--primary">＋ プロジェクト登録</button>} />
    <section className="summary-strip"><div><small>全プロジェクト</small><strong>{projects.length}</strong></div><div><small>進行中</small><strong>2</strong></div><div><small>総予算</small><strong>¥1,240M</strong></div><div><small>予算消化率</small><strong>18.6%</strong></div></section>
    <section className="panel"><div className="filters"><label className="search">⌕<input aria-label="プロジェクト検索" value={query} onChange={(e) => setQuery(e.target.value)} placeholder="コード・名称・事業者で検索" /></label><select aria-label="状態" value={status} onChange={(e) => setStatus(e.target.value)}><option>すべて</option><option>進行中</option><option>計画中</option><option>完了</option></select><span>{visible.length} 件を表示</span></div>
      <div className="table-wrap"><table><thead><tr><th>プロジェクト</th><th>事業者（架空）</th><th>期間</th><th>予算</th><th>消化率</th><th>状態</th><th /></tr></thead><tbody>{visible.map((p, index) => <tr key={p.id}><td><Link className="project-link" to={`/projects/${p.id}`}><span className="project-icon">{String(index + 1).padStart(2, '0')}</span><span><strong>{p.projectName}</strong><small className="code">{p.projectCode}</small></span></Link></td><td>{p.clientName}</td><td>{p.startDate}<small>〜 {p.endDate}</small></td><td className="amount">¥{(p.budgetAmount / 1000000).toLocaleString()}M</td><td><div className="mini-progress"><i style={{ width: `${[23, 5, 84, 11][index] ?? 10}%` }} /></div><small>{[23, 5, 84, 11][index] ?? 10}%</small></td><td><StatusBadge value={p.status} /></td><td>›</td></tr>)}</tbody></table></div>
    </section>
  </>;
}

