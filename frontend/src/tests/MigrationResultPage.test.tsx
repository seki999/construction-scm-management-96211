import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { MigrationResultPage } from '../pages/MigrationResultPage';

/** 移行件数サマリーとエラーレコードが同じ画面で追跡できることを確認する。 */
test('移行結果とエラーを表示する', () => {
  render(<MemoryRouter><MigrationResultPage /></MemoryRouter>);
  expect(screen.getByText('データ移行コントロール')).toBeInTheDocument();
  expect(screen.getByText('1,238')).toBeInTheDocument();
  expect(screen.getByText('LEGACY-PJ-0088')).toBeInTheDocument();
});

