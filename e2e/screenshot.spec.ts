import { expect, test } from '@playwright/test';
import path from 'node:path';

const captures = [
  ['/', 'SCM オペレーション概要', 'dashboard.png'],
  ['/projects', 'プロジェクト管理', 'projects.png'],
  ['/purchase-orders', '発注管理', 'purchase-orders.png'],
  ['/migration', 'データ移行コントロール', 'migration-result.png'],
  ['/test-status', 'テスト・システム状態', 'test-result.png'],
] as const;

/** 各業務ルートを直接訪問し、描画完了後に README 用 PNG を保存する。 */
for (const [route, heading, fileName] of captures) {
  test(`${heading} のスクリーンショット`, async ({ page }) => {
    await page.goto(route);
    await expect(page.getByRole('heading', { name: heading })).toBeVisible();
    await page.screenshot({ path: path.resolve(process.cwd(), 'screenshots', fileName), fullPage: true });
  });
}

