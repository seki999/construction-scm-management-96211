import { NavLink, Outlet } from 'react-router-dom';

const nav = [
  ['/', '▦', 'ダッシュボード'], ['/projects', '▤', 'プロジェクト'],
  ['/purchase-orders', '◫', '発注管理'], ['/suppliers', '◇', 'サプライヤー'],
  ['/migration', '⇄', 'データ移行'], ['/test-status', '✓', '品質ステータス'],
];

/** 全業務画面のナビゲーションと簡易 mock login 表示を提供する。 */
export function Layout() {
  return <div className="app-shell">
    <aside className="sidebar">
      <div className="brand"><span className="brand-mark">CS</span><div><strong>CONSTRUCT SCM</strong><small>Operations Portal</small></div></div>
      <p className="nav-label">OPERATIONS</p>
      <nav>{nav.map(([to, icon, label]) => <NavLink key={to} to={to} end={to === '/'}><span>{icon}</span>{label}</NavLink>)}</nav>
      <div className="sidebar-note"><span className="pulse" /> API 接続監視中<small>Mock role: OPERATOR</small></div>
    </aside>
    <main className="main-area">
      <div className="topbar"><div><span className="environment">LOCAL / PORTFOLIO</span><span className="sync">最終同期 21:40</span></div><div className="operator"><span>通知 2</span><span className="avatar">OP</span><div><strong>運用担当者</strong><small>OPERATOR</small></div></div></div>
      <div className="content"><Outlet /></div>
    </main>
  </div>;
}

