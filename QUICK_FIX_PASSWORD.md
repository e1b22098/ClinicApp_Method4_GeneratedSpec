# パスワード問題のクイック修正

## 問題

ログに以下のエラーが表示されています：
```
Failed to authenticate since password does not match stored value
```

データベースに保存されているBCryptハッシュが正しくない可能性があります。

## 解決方法

### 方法1: アプリケーション経由でハッシュを生成（推奨）

1. **アプリケーションを再起動**（`PasswordHashController`を追加したので）

2. **ブラウザで以下のURLにアクセス**:
   ```
   http://localhost:8080/generate-hash?password=admin123
   ```

3. **表示されたSQLをコピーして実行**:
   - 表示されたSQL文をコピー
   - MySQL Workbenchまたはコマンドラインで実行

### 方法2: 直接SQLで更新

以下のSQLを実行して、管理者アカウントを再作成：

```sql
USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいハッシュで作成（方法1で生成したハッシュを使用）
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '生成されたハッシュをここに貼り付け');
```

### 方法3: 一時的にパスワード検証をスキップ（開発用のみ）

開発環境でのみ使用してください。本番環境では絶対に使用しないでください。

## エラーが発生する場合

### エラー: 404 Not Found

`/generate-hash`エンドポイントにアクセスできない場合：

1. アプリケーションが正しく起動しているか確認
2. `SecurityConfig.java`で`/generate-hash`が許可されているか確認
3. アプリケーションを再起動

### エラー: データベース接続エラー

1. MySQLが起動しているか確認
2. `application.properties`の接続情報を確認

## 確認

パスワードを更新した後：

1. アプリケーションを再起動（必要に応じて）
2. 再度ログインを試す：
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

## 注意事項

- `PasswordHashController`は開発用です。本番環境では削除してください。
- BCryptハッシュは実行のたびに異なる値が生成されますが、すべて同じパスワードと一致します。

