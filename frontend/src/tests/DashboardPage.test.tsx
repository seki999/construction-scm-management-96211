import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { DashboardPage } from '../pages/DashboardPage';

/** API 停止時も中立 fallback データで KPI と最近の発注が表示されることを確認する。 */
test('ダッシュボードの主要指標を表示する', async () => {
  render(<MemoryRouter><DashboardPage /></MemoryRouter>);
  expect(screen.getByRole('heading', { name: 'SCM オペレーション概要' })).toBeInTheDocument();
  expect(await screen.findByText('今月の発注金額')).toBeInTheDocument();
  expect(screen.getByText('最近の発注')).toBeInTheDocument();
});

