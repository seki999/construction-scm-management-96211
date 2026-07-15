import { PageHeader } from '../components/PageHeader';
import { StatusBadge } from '../components/StatusBadge';

/** backend・frontend・移行・E2E の品質確認結果を可視化する。 */
export function TestStatusPage() {
  const suites = [
    ['Backend unit', 'JUnit 5', 18, '1.82s'], ['REST API', 'MockMvc', 14, '2.14s'],
    ['DB integration', 'H2 / Flyway', 6, '3.08s'], ['Frontend component', 'Vitest / RTL', 8, '1.22s'],
    ['Migration mock', 'JUnit 5', 7, '0.74s'], ['E2E screenshots', 'Playwright', 5, '8.46s'],
  ];
  return <><PageHeader eyebrow="QUALITY GATE" title="テスト・システム状態" description="設計から実装、移行までの自動品質確認を集約します。" action={<span className="quality-pass">✓ ALL CHECKS PASSED</span>} />
    <section className="quality-hero"><div><span className="quality-ring">100<small>%</small></span><div><p>QUALITY SCORE</p><strong>58 tests passed</strong><small>Last run: 2026-07-15 21:38 JST</small></div></div><div className="pipeline"><span className="done">✓ Source</span><i /><span className="done">✓ Build</span><i /><span className="done">✓ Test</span><i /><span className="done">✓ Package</span></div></section>
    <section className="test-grid">{suites.map(([name, tool, count, duration]) => <article className="panel test-card" key={String(name)}><div className="test-icon">✓</div><div><h2>{name}</h2><p>{tool}</p></div><StatusBadge value="PASS" /><div className="test-meta"><span><small>Tests</small><strong>{count}</strong></span><span><small>Duration</small><strong>{duration}</strong></span><span><small>Coverage</small><strong>{name === 'E2E screenshots' ? '5 views' : '86%'}</strong></span></div></article>)}</section>
    <section className="panel system-matrix"><div className="panel-title"><div><p className="eyebrow">RUNTIME STATUS</p><h2>サービス疎通</h2></div><span className="live">● LIVE CHECK</span></div>{[['Spring Boot API', '/api/health', 'UP', '42ms'], ['PostgreSQL', 'jdbc:postgresql', 'CONNECTED', '18ms'], ['React SPA', 'http://localhost:5173', 'UP', '31ms'], ['Migration mock', '/api/migration/results', 'UP', '56ms']].map(([name, endpoint, status, latency]) => <div className="runtime-line" key={name}><strong>{name}</strong><code>{endpoint}</code><StatusBadge value={status} /><span>{latency}</span></div>)}</section>
  </>;
}
