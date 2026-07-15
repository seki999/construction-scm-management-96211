/** 業務ステータスを色だけに依存せず文字付きで表示する。 */
export function StatusBadge({ value }: { value: string }) {
  const tone = ['完了', '承認済', '納品済', '取引中', 'UP', 'PASS'].some((v) => value.includes(v))
    ? 'success' : ['エラー', '失敗'].some((v) => value.includes(v)) ? 'danger' : 'warning';
  return <span className={`status status--${tone}`}>{value}</span>;
}

