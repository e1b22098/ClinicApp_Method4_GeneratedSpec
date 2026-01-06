# データベースセットアップ手順

## 概要

このドキュメントでは、病院診療予約管理システムのデータベースセットアップ手順を説明します。

## 前提条件

- MySQL 8.0以上がインストールされていること
- MySQLのrootパスワードを知っていること

## セットアップ方法

### 方法1: セットアップスクリプトを使用（推奨）

#### Windowsの場合

**PowerShellスクリプトを使用:**
```powershell
cd database
.\setup.ps1
```

**バッチファイルを使用:**
```cmd
cd database
setup.bat
```

スクリプトを実行すると、MySQLのrootパスワードの入力が求められます。
パスワードを入力すると、データベースとテーブルが自動的に作成されます。

#### 手動でSQLを実行する場合

1. MySQLコマンドラインまたはMySQL Workbenchを開く

2. 以下のコマンドでSQLファイルを実行:
   ```bash
   mysql -u root -p < database/setup.sql
   ```

   または、MySQL Workbenchで `database/setup.sql` を開いて実行

### 方法2: クイックセットアップ（既存データを削除して再作成）

既存のデータベースを完全に削除して再作成する場合:

```bash
mysql -u root -p < database/quick-setup.sql
```

**注意:** この方法は既存のデータをすべて削除します。

## セットアップ後の確認

データベースが正常に作成されたことを確認:

```sql
USE clinic_booking_db;
SHOW TABLES;
```

以下の4つのテーブルが表示されるはずです:
- `admins` (管理者)
- `bookings` (予約)
- `business_days` (営業日)
- `patients` (患者)

## 初期データ

セットアップ後、以下の管理者アカウントでログインできます:

- **管理者ID**: `admin`
- **パスワード**: `admin123`

また、今後30日間の営業日が自動的に登録されます。

## アプリケーション設定

データベースセットアップ後、`src/main/resources/application.properties`でデータベース接続情報を確認・設定してください:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinic_booking_db?useSSL=false&serverTimezone=Asia/Tokyo&characterEncoding=UTF-8
spring.datasource.username=root
spring.datasource.password=your_password
```

`your_password` を実際のMySQLのrootパスワードに置き換えてください。

## トラブルシューティング

### エラー: Access denied for user 'root'@'localhost'

- MySQLのrootパスワードが正しいか確認してください
- MySQLサービスが起動しているか確認してください

### エラー: Unknown database 'clinic_booking_db'

- `database/setup.sql`が正常に実行されたか確認してください
- 手動でデータベースを作成する場合:
  ```sql
  CREATE DATABASE clinic_booking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
  ```

### エラー: Table already exists

- テーブルが既に存在する場合は、`database/quick-setup.sql`を使用して再作成するか、既存のテーブルをそのまま使用できます

### MySQLコマンドが見つからない

- MySQLがPATHに追加されているか確認してください
- MySQL Workbenchを使用する場合は、SQLファイルを開いて実行してください

## 次のステップ

1. データベースセットアップが完了したら、アプリケーションを起動:
   ```bash
   mvn spring-boot:run
   ```

2. ブラウザでアクセス:
   - トップページ: http://localhost:8080/
   - 管理者ログイン: http://localhost:8080/admin/login

3. 管理者アカウントでログインして動作確認

## データベース構造

詳細は `database/README.md` を参照してください。

