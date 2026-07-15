# スクリーンショット

このディレクトリの5画像は、`e2e/screenshot.spec.ts` が実際の React SPA を Chromium で開いて生成したものです。プレースホルダーではありません。

| ファイル | 対象 URL | 内容 |
|---|---|---|
| `dashboard.png` | `/` | KPI、予算消化、システム状態、最近の発注 |
| `projects.png` | `/projects` | プロジェクト検索・一覧・進捗 |
| `purchase-orders.png` | `/purchase-orders` | 発注集計、複合フィルター、発注明細 |
| `migration-result.png` | `/migration` | 取込フロー、件数照合、移行エラー |
| `test-result.png` | `/test-status` | テストスイート、quality gate、サービス疎通 |

再生成:

```bash
npm install
npm --prefix frontend install
npx playwright install chromium
npm run screenshots
```

1440 × 1000 の viewport を固定し、README 更新時も同じ構図で比較できるようにしています。

