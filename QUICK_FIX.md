# パスワード問題のクイック修正

## 問題
`/generate-hash`エンドポイントが404エラーを返しています。これは、JARファイルに新しいコントローラーが含まれていないためです。

## 解決方法（最も簡単）

### ステップ1: PasswordHashUtil.javaを実行

1. **VSCodeで`src/main/java/com/unknownclinic/appointment/util/PasswordHashUtil.java`を開く**
2. **「Run」ボタンをクリック**（または`F5`キー）
   - これで新しいハッシュが生成され、SQL文が表示されます

### ステップ2: 表示されたSQLを実行

表示されたSQLをコピーして、以下のいずれかの方法で実行：

#### 方法A: PowerShellで実行
```powershell
# 表示されたSQLをファイルに保存（例: update-password.sql）
# その後、以下を実行
Get-Content .\update-password.sql -Raw -Encoding UTF8 | mysql -u root -p
```

#### 方法B: MySQLコマンドラインで直接実行
```sql
USE clinic_booking_db;
DELETE FROM admins WHERE admin_id_string = 'admin';
INSERT INTO admins (admin_id_string, password) VALUES ('admin', '表示されたハッシュをここに貼り付け');
```

### ステップ3: アプリケーションを再起動

1. アプリケーションを停止（Ctrl+C）
2. 再度起動
3. ログインを試す：
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

## 代替方法: 既存のハッシュを確認

既存のsetup.sqlで使用しているハッシュが正しいか確認：

```sql
USE clinic_booking_db;
SELECT admin_id_string, password FROM admins;
```

このハッシュが`admin123`と一致しない場合は、上記の方法で新しいハッシュを生成してください。

## 注意

- BCryptは毎回異なるハッシュを生成しますが、すべて同じパスワードと一致します
- ハッシュは60文字の長さです
- ハッシュは`$2a$10$`で始まります

