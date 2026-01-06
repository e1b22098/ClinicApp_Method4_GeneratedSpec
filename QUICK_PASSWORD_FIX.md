# パスワード問題のクイック修正

## 現在の状況

- 管理者アカウントはデータベースに存在する
- パスワードハッシュが正しくないため、ログインできない
- `/generate-hash`エンドポイントが404エラー（JARファイルに含まれていない）

## 最も簡単な解決方法

### 方法1: アプリケーションを再ビルド（推奨）

VSCodeのターミナルで、プロジェクトディレクトリにいることを確認：

```powershell
# 現在のディレクトリを確認
Get-Location
Test-Path pom.xml

# パッケージ化（新しいコントローラーを含む）
mvn package -DskipTests

# 新しいJARファイルを実行
java -jar target/appointment-1.0.0.jar
```

その後、`http://localhost:8080/generate-hash?password=admin123`にアクセスして、表示されたSQLを実行してください。

### 方法2: VSCodeから直接実行

1. `AppointmentApplication.java`を開く
2. `Ctrl+Shift+P`でコマンドパレットを開く
3. 「Java: Reload Projects」を選択
4. プロジェクトが読み込まれるまで待つ
5. `AppointmentApplication.java`で「Run」ボタンをクリック

これで新しいコントローラーが含まれた状態で実行されます。

### 方法3: 既存のハッシュを試す

データベースに既に保存されているハッシュが正しい可能性もあります。以下のSQLで確認：

```sql
USE clinic_booking_db;
SELECT admin_id_string, LEFT(password, 20) AS password_prefix FROM admins;
```

## 次のステップ

1. **アプリケーションを再ビルドまたは再起動**
2. **`/generate-hash`エンドポイントにアクセス**
3. **表示されたSQLを実行**
4. **再度ログインを試す**

## 確認

ログインできるようになったら、`PasswordHashController`は本番環境では削除してください。

