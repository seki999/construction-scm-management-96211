import { useState } from 'react';
import { migrationErrors, migrationJobs } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';

/** 旧システム取込の実行、件数照合、エラー確認を一連で示す画面。 */
export function MigrationResultPage() {
  const job = migrationJobs[0]; const [running, setRunning] = useState(false);
  const run = () => { setRunning(true); window.setTimeout(() => setRunning(false), 900); };
  return <><PageHeader eyebrow="REPLACEMENT / MIGRATION" title="データ移行コントロール" description="旧システムデータの取込・変換・検証結果を追跡します。" action={<button className="button button--primary" onClick={run}>{running ? '検証実行中…' : '⇧ 移行データを取り込む'}</button>} />
    <section className="migration-flow">{[['01', '旧データ取込', '1,250件'], ['02', '形式変換', '完了'], ['03', '整合性検証', '12件要確認'], ['04', '新形式登録', '1,238件']].map(([n, label, value], i) => <article key={n} className={i === 2 ? 'attention' : ''}><span>{n}</span><div><small>{label}</small><strong>{value}</strong></div>{i < 3 && <b>→</b>}</article>)}</section>
    <section className="migration-grid"><article className="panel migration-score"><div className="panel-title"><div><p className="eyebrow">LATEST RESULT</p><h2>{job.jobName}</h2></div><StatusBadge value={job.status} /></div><div className="donut" style={{ '--percent': '99.04%' } as React.CSSProperties}><div><strong>99.04%</strong><small>成功率</small></div></div><div className="migration-counts"><span><small>取込総数</small><strong>{job.totalCount.toLocaleString()}</strong></span><span className="success-text"><small>成功</small><strong>{job.successCount.toLocaleString()}</strong></span><span className="danger-text"><small>エラー</small><strong>{job.errorCount}</strong></span></div></article>
      <article className="panel"><div className="panel-title"><div><p className="eyebrow">VALIDATION</p><h2>検証チェック</h2></div><span>4 / 5 PASS</span></div>{[['件数突合', 'PASS'], ['必須項目', 'PASS'], ['参照整合性', '12 ERROR'], ['金額フォーマット', 'PASS'], ['重複チェック', 'PASS']].map(([label, value]) => <div className="check-line" key={label}><span>{label}</span><StatusBadge value={value} /></div>)}</article></section>
    <section className="panel"><div className="panel-title"><div><p className="eyebrow">ERROR RECORDS</p><h2>要確認レコード</h2></div><button className="text-button">CSVを出力</button></div><table><thead><tr><th>旧レコードID</th><th>検証エラー</th><th>ジョブID</th><th>記録日時</th><th>対応状態</th></tr></thead><tbody>{migrationErrors.map((e) => <tr key={e.id}><td className="code">{e.sourceRecordId}</td><td>{e.errorMessage}</td><td>JOB-{String(e.migrationJobId).padStart(4, '0')}</td><td>{e.createdAt.replace('T', ' ')}</td><td><StatusBadge value="未対応" /></td></tr>)}</tbody></table></section>
  </>;
}

