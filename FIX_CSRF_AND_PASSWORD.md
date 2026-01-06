# CSRFとパスワード問題の修正

## 修正内容

### 1. CSRFトークンの追加

管理者ログインフォームと患者ログインフォームにCSRFトークンを追加しました。

### 2. `/generate-hash`エンドポイントの改善

- `produces = MediaType.TEXT_PLAIN_VALUE`を追加
- `password`パラメータをオプションに（デフォルト値: `admin123`）

## 次のステップ

### 1. アプリケーションを再起動

設定を変更したので、アプリケーションを再起動してください。

### 2. パスワードハッシュを生成

ブラウザで以下のURLにアクセス：
```
http://localhost:8080/generate-hash?password=admin123
```

または、パラメータなしで：
```
http://localhost:8080/generate-hash
```

### 3. 表示されたSQLを実行

表示されたSQL文をコピーして、MySQLで実行してください。

### 4. 再度ログイン

- URL: http://localhost:8080/admin/login
- 管理者ID: `admin`
- パスワード: `admin123`

## トラブルシューティング

### `/generate-hash`がエラーを返す場合

1. アプリケーションが正しく起動しているか確認
2. コンソールにエラーメッセージがないか確認
3. ブラウザの開発者ツール（F12）でネットワークタブを確認

### まだログインできない場合

1. データベースのパスワードが正しく更新されているか確認：
   ```sql
   SELECT admin_id_string, LEFT(password, 10) FROM admins;
   ```

2. アプリケーションを再起動

3. ブラウザのキャッシュをクリア

