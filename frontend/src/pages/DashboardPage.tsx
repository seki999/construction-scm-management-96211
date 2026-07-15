import { useEffect, useState } from 'react';
import { api, withFallback } from '../api/client';
import { orders } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';
import type { PurchaseOrder } from '../types';

type Dashboard = { projectCount: number; purchaseOrderCount: number; monthlyOrderAmount: number; migratedRecordCount: number; recentOrders: PurchaseOrder[]; apiStatus: string; databaseStatus: string };
const fallback: Dashboard = { projectCount: 4, purchaseOrderCount: 18, monthlyOrderAmount: 166900000, migratedRecordCount: 1238, recentOrders: orders.slice(0, 4), apiStatus: 'UP', databaseStatus: 'CONNECTED' };
const yen = (value: number) => `¥${Math.round(value / 10000).toLocaleString('ja-JP')}万`;

/** 経営・運用担当者が SCM 全体を一画面で把握するトップページ。 */
export function DashboardPage() {
  const [data, setData] = useState(fallback);
  useEffect(() => { void withFallback(api<Dashboard>('/dashboard'), fallback).then(setData); }, []);
  return <>
    <PageHeader eyebrow="OVERVIEW / 2026.07" title="SCM オペレーション概要" description="プロジェクト・発注・データ移行の状況を横断して確認します。" action={<button className="button button--primary">＋ 新規発注</button>} />
    <section className="kpi-grid">
      <article className="kpi"><span className="kpi-icon blue">PJ</span><div><p>進行プロジェクト</p><strong>{data.projectCount}</strong><small>うち進行中 2件</small></div></article>
      <article className="kpi"><span className="kpi-icon violet">PO</span><div><p>発注件数</p><strong>{data.purchaseOrderCount}</strong><small>承認待ち 3件</small></div></article>
      <article className="kpi"><span className="kpi-icon amber">¥</span><div><p>今月の発注金額</p><strong className="money">{yen(data.monthlyOrderAmount)}</strong><small className="up">前月比 +8.4%</small></div></article>
      <article className="kpi"><span className="kpi-icon green">⇄</span><div><p>移行済みレコード</p><strong>{data.migratedRecordCount.toLocaleString()}</strong><small>成功率 99.0%</small></div></article>
    </section>
    <section className="dashboard-grid">
      <article className="panel span-2"><div className="panel-title"><div><p className="eyebrow">COST CONTROL</p><h2>プロジェクト予算消化状況</h2></div><button className="text-button">詳細を見る →</button></div>
        {[['中央エリア物流拠点整備', 111.2, 480, 23], ['北地区オフィス改修', 12.6, 260, 5], ['湾岸エリア設備更新', 35.2, 325, 11]].map(([name, used, budget, percent]) => <div className="budget-row" key={String(name)}><div><strong>{name}</strong><small>発注済 ¥{used}M / 予算 ¥{budget}M</small></div><div className="progress"><i style={{ width: `${percent}%` }} /></div><b>{percent}%</b></div>)}
      </article>
      <article className="panel health"><div className="panel-title"><div><p className="eyebrow">SYSTEM HEALTH</p><h2>システム状態</h2></div><span className="live">● LIVE</span></div>
        <div className="health-score"><div><strong>99.98%</strong><small>直近30日の稼働率</small></div><span>正常</span></div>
        {[['Spring Boot API', data.apiStatus], ['PostgreSQL', data.databaseStatus], ['Migration Worker', 'IDLE']].map(([name, status]) => <div className="health-line" key={name}><span>{name}</span><StatusBadge value={status} /></div>)}
      </article>
      <article className="panel span-3"><div className="panel-title"><div><p className="eyebrow">RECENT ORDERS</p><h2>最近の発注</h2></div><button className="text-button">発注一覧 →</button></div>
        <div className="table-wrap"><table><thead><tr><th>発注番号</th><th>発注内容 / プロジェクト</th><th>サプライヤー</th><th>金額</th><th>納期</th><th>状態</th></tr></thead><tbody>{data.recentOrders.map((o) => <tr key={o.id}><td className="code">{o.orderNumber}</td><td><strong>{o.orderTitle}</strong><small>{o.projectName}</small></td><td>{o.supplierName}</td><td className="amount">{yen(o.orderAmount)}</td><td>{o.deliveryDate}</td><td><StatusBadge value={o.status} /></td></tr>)}</tbody></table></div>
      </article>
    </section>
  </>;
}

