import { fireEvent, render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { PurchaseOrdersPage } from '../pages/PurchaseOrdersPage';

/** 発注ステータスの絞り込みが業務一覧に反映されることを確認する。 */
test('承認済の発注だけを表示できる', async () => {
  render(<MemoryRouter><PurchaseOrdersPage /></MemoryRouter>);
  fireEvent.change(screen.getByLabelText('発注状態'), { target: { value: '承認済' } });
  expect(await screen.findByText('基礎工事向け資材一式')).toBeInTheDocument();
  expect(screen.queryByText('空調設備機器')).not.toBeInTheDocument();
});

