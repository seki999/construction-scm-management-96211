import { defineConfig, devices } from '@playwright/test';

/** 実際の Vite SPA を起動して同一 viewport の成果画像を生成する。 */
export default defineConfig({
  testDir: '.',
  testMatch: 'screenshot.spec.ts',
  timeout: 30_000,
  fullyParallel: false,
  use: {
    baseURL: 'http://127.0.0.1:5173',
    viewport: { width: 1440, height: 1000 },
    colorScheme: 'light',
    trace: 'retain-on-failure',
  },
  webServer: {
    command: 'npm --prefix ../frontend run dev -- --host 127.0.0.1',
    url: 'http://127.0.0.1:5173',
    reuseExistingServer: true,
    timeout: 120_000,
  },
  projects: [{ name: 'chromium', use: { ...devices['Desktop Chrome'] } }],
});
