import { FormEvent, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { orders, projects, suppliers } from '../api/mockData';
import { PageHeader } from '../components/PageHeader';

/** 発注登録・編集を共通化し、必須項目と金額・日付を画面側でも検証する。 */
export function PurchaseOrderFormPage() {
  const id = Number(useParams().orderId); const current = orders.find((o) => o.id === id); const [message, setMessage] = useState('');
  const submit = (e: FormEvent<HTMLFormElement>) => { e.preventDefault(); const form = e.currentTarget; setMessage(form.checkValidity() ? '入力内容を確認しました。API へ登録できます。' : '必須項目を確認してください。'); };
  return <><Link className="back" to="/purchase-orders">← 発注一覧</Link><PageHeader eyebrow="PURCHASE ORDER" title={current ? '発注情報を編集' : '発注を登録'} description="プロジェクトとサプライヤーを指定し、発注条件を登録します。" />
    <form className="panel form" onSubmit={submit}><div className="form-section"><h2>基本情報</h2><div className="form-grid"><label>発注番号<input required defaultValue={current?.orderNumber ?? 'PO-260706'} /></label><label>発注タイトル<input required defaultValue={current?.orderTitle ?? ''} placeholder="例: 建設資材一式" /></label><label>プロジェクト<select required defaultValue={current?.projectId ?? ''}><option value="">選択してください</option>{projects.map((p) => <option value={p.id} key={p.id}>{p.projectName}</option>)}</select></label><label>サプライヤー<select required defaultValue={current?.supplierId ?? ''}><option value="">選択してください</option>{suppliers.map((s) => <option value={s.id} key={s.id}>{s.supplierName}</option>)}</select></label></div></div>
      <div className="form-section"><h2>発注条件</h2><div className="form-grid"><label>発注金額（円）<input required min="1" type="number" defaultValue={current?.orderAmount ?? ''} /></label><label>ステータス<select defaultValue={current?.status ?? '申請中'}><option>申請中</option><option>承認待ち</option><option>承認済</option><option>納品待ち</option><option>納品済</option></select></label><label>発注日<input required type="date" defaultValue={current?.orderDate ?? '2026-07-15'} /></label><label>納品予定日<input required type="date" defaultValue={current?.deliveryDate ?? '2026-08-31'} /></label></div></div>
      {message && <p className="form-message">{message}</p>}<div className="form-actions"><Link className="button" to="/purchase-orders">キャンセル</Link><button className="button button--primary" type="submit">入力内容を確認</button></div></form></>;
}

