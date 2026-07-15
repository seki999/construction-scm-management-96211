import { fireEvent, render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { ProjectsPage } from '../pages/ProjectsPage';

/** 検索条件によって対象プロジェクトだけが残ることを確認する。 */
test('プロジェクト名称で絞り込める', async () => {
  render(<MemoryRouter><ProjectsPage /></MemoryRouter>);
  const search = screen.getByLabelText('プロジェクト検索');
  fireEvent.change(search, { target: { value: 'オフィス' } });
  expect(await screen.findByText('北地区オフィス改修')).toBeInTheDocument();
  expect(screen.queryByText('中央エリア物流拠点整備')).not.toBeInTheDocument();
});

