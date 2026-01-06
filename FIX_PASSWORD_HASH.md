# パスワードハッシュ修正手順

## 問題

ログを見ると、パスワード検証が失敗しています：
```
Failed to authenticate since password does not match stored value
```

これは、データベースに保存されているBCryptハッシュが正しくないことを意味します。

## 解決方法

### 方法1: アプリケーション経由でハッシュを生成（推奨）

1. **アプリケーションを起動**

2. **ブラウザで以下のURLにアクセス**:
   ```
   http://localhost:8080/generate-hash?password=admin123
   ```

3. **表示されたSQLを実行**:
   - 表示されたSQL文をコピー
   - MySQLで実行してパスワードを更新

4. **再度ログインを試す**:
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

### 方法2: 直接SQLで更新

以下のSQLを実行（ハッシュは実行時に生成されるため、方法1を推奨）：

```sql
USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいハッシュで作成（方法1で生成したハッシュを使用）
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '生成されたハッシュをここに貼り付け');
```

## 注意事項

- `PasswordHashController`は開発用です。本番環境では削除してください。
- パスワードハッシュは実行のたびに異なる値が生成されますが、すべて`admin123`と一致します。

