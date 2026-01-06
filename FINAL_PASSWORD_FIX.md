# パスワード問題の最終解決方法

## 問題

`/generate-hash`エンドポイントが404エラーを返しています。これは、JARファイルに新しいコントローラーが含まれていないためです。

## 解決方法

### 方法1: Javaユーティリティクラスを実行（推奨）

1. **`PasswordHashUtil.java`を実行**:
   - VSCodeで`PasswordHashUtil.java`を開く
   - 「Run」ボタンをクリック
   - または、ターミナルで：
     ```powershell
     # コンパイル
     javac -cp "target/classes;target/dependency/*" src/main/java/com/unknownclinic/appointment/util/PasswordHashUtil.java
     
     # 実行
     java -cp "target/classes;target/dependency/*" com.unknownclinic.appointment.util.PasswordHashUtil
     ```

2. **表示されたSQLをコピー**

3. **MySQLで実行**:
   ```powershell
   Get-Content .\database\update-password-now.sql -Raw -Encoding UTF8 | mysql -u root -p
   ```
   または、表示されたSQLを直接実行

### 方法2: 既存のsetup.sqlのハッシュを確認

`database/setup.sql`で使用しているハッシュが正しいか確認：

```sql
USE clinic_booking_db;
SELECT admin_id_string, password FROM admins;
```

このハッシュが`admin123`と一致しない場合は、新しいハッシュを生成する必要があります。

### 方法3: アプリケーションを再ビルド

```powershell
# パッケージ化
mvn package -DskipTests

# 新しいJARファイルを実行
java -jar target/appointment-1.0.0.jar
```

その後、`http://localhost:8080/generate-hash?password=admin123`にアクセス

## 最も簡単な方法

`PasswordHashUtil.java`をVSCodeで実行するのが最も簡単です：

1. `src/main/java/com/unknownclinic/appointment/util/PasswordHashUtil.java`を開く
2. 「Run」ボタンをクリック
3. 表示されたSQLをコピー
4. MySQLで実行

## 確認

パスワードを更新した後：

1. アプリケーションを再起動（必要に応じて）
2. 再度ログイン：
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

