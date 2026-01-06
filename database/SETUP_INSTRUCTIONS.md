# データベースセットアップ実行手順

## 簡単な方法（推奨）

### 方法1: MySQLコマンドラインで直接実行

1. コマンドプロンプトまたはPowerShellを開く
2. プロジェクトの`database`フォルダに移動
3. 以下のコマンドを実行:

```bash
mysql -u root -p < setup.sql
```

パスワードの入力が求められるので、MySQLのrootパスワードを入力してください。

### 方法2: MySQL Workbenchを使用

1. MySQL Workbenchを起動
2. データベースに接続
3. File > Open SQL Script で `database/setup.sql` を開く
4. 実行ボタンをクリック（または Ctrl+Shift+Enter）

### 方法3: シンプルなPowerShellスクリプト

```powershell
cd database
.\setup-simple.ps1
```

## セットアップ後の確認

データベースが正常に作成されたことを確認:

```sql
USE clinic_booking_db;
SHOW TABLES;
```

以下の4つのテーブルが表示されるはずです:
- `admins`
- `bookings`
- `business_days`
- `patients`

## アプリケーション設定

`src/main/resources/application.properties`でデータベースパスワードを設定:

```properties
spring.datasource.password=your_mysql_password
```

## トラブルシューティング

### MySQLコマンドが見つからない場合

MySQLがPATHに追加されていない可能性があります。以下のいずれかの方法で実行できます:

1. MySQLのフルパスを使用:
   ```bash
   "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p < database\setup.sql
   ```

2. MySQL Workbenchを使用（上記の方法2）

### パスワードエラーの場合

- MySQLのrootパスワードが正しいか確認してください
- パスワードに特殊文字が含まれている場合は、引用符で囲む必要がある場合があります

