# 管理者ログイン問題の解決方法

## 問題

管理者ID: `admin`、パスワード: `admin123`でログインできない。

## 解決手順

### 1. データベースの確認

管理者アカウントが正しく登録されているか確認：

```powershell
Get-Content .\database\check-admin.sql -Raw -Encoding UTF8 | mysql -u root -p
```

または、MySQL Workbenchで以下を実行：

```sql
USE clinic_booking_db;
SELECT admin_id_string, LENGTH(password) AS password_length FROM admins;
```

### 2. 管理者アカウントの再作成

管理者アカウントが存在しない、またはパスワードが正しくない場合：

```sql
USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 管理者アカウントを作成（パスワード: admin123）
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');
```

### 3. アプリケーションの再起動

設定を変更した場合は、アプリケーションを再起動してください。

### 4. ログインの再試行

- URL: http://localhost:8080/admin/login
- 管理者ID: `admin`
- パスワード: `admin123`

## 修正内容

`SecurityConfig.java`に以下を追加しました：

1. `UserDetailsService`の明示的な設定
2. フォームパラメータ名の明示的な指定（`username`、`password`）

これにより、Spring Securityが正しく認証を行うようになります。

## トラブルシューティング

### まだログインできない場合

1. **データベース接続を確認**
   - `application.properties`でMySQLのパスワードが正しいか確認

2. **ログを確認**
   - アプリケーションのコンソールにエラーメッセージがないか確認

3. **パスワードハッシュの確認**
   - データベースのパスワードハッシュが正しいか確認
   - BCryptハッシュは`$2a$10$`で始まる必要があります

4. **管理者アカウントの再作成**
   - 上記のSQLを実行して管理者アカウントを再作成

