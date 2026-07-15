import type { ReactNode } from 'react';

/** 各画面の目的と主要操作を同じ位置に配置する共通ヘッダー。 */
export function PageHeader({ eyebrow, title, description, action }: { eyebrow: string; title: string; description: string; action?: ReactNode }) {
  return <header className="page-header">
    <div><p className="eyebrow">{eyebrow}</p><h1>{title}</h1><p className="page-description">{description}</p></div>
    {action && <div>{action}</div>}
  </header>;
}

