const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080/api';

/**
 * API 呼び出しの共通処理。mock role を明示し、非 2xx を画面側で扱える例外に変換する。
 */
export async function api<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...init,
    headers: { 'Content-Type': 'application/json', 'X-Mock-Role': 'OPERATOR', ...init?.headers },
  });
  if (!response.ok) throw new Error(`API request failed: ${response.status}`);
  return response.json() as Promise<T>;
}

/** API 停止時だけ安全な表示用データへ切り替え、画面設計を確認可能にする。 */
export async function withFallback<T>(request: Promise<T>, fallback: T): Promise<T> {
  try { return await request; } catch { return fallback; }
}

