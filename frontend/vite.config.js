import { defineConfig } from 'vitest/config';
import react from '@vitejs/plugin-react';
// 開発・テスト・ビルドで同じ React 変換設定を利用する。
export default defineConfig({
    plugins: [react()],
    server: { port: 5173, host: '0.0.0.0' },
    test: {
        environment: 'jsdom',
        setupFiles: './src/tests/setup.ts',
        css: true,
        globals: true,
    },
});
