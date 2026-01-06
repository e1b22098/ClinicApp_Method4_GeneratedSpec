# データベースセットアップ手順

## 前提条件

- MySQL 8.0以上がインストールされていること
- MySQLに接続する権限があること

## セットアップ方法

### 方法1: SQLスクリプトを直接実行（推奨）

1. MySQLコマンドラインまたはMySQL Workbench等のツールでMySQLに接続します

2. `database/setup.sql`ファイルを実行します

   **コマンドラインの場合:**
   ```bash
   mysql -u root -p < database/setup.sql
   ```
   
   **MySQL Workbenchの場合:**
   - File > Open SQL Script で `database/setup.sql` を開く
   - 実行ボタンをクリック

3. データベースが正常に作成されたことを確認
   ```sql
   USE clinic_booking_db;
   SHOW TABLES;
   ```

### 方法2: Spring Bootの自動初期化を使用

`src/main/resources/application.properties`の以下の行のコメントを外します：

```properties
spring.sql.init.mode=always
spring.sql.init.schema-locations=classpath:schema.sql
spring.sql.init.data-locations=classpath:data.sql
```

**注意:** この方法は、データベースが既に存在している必要があります。
データベースは手動で作成してください：

```sql
CREATE DATABASE clinic_booking_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## データベース接続設定

`src/main/resources/application.properties`でデータベース接続情報を設定してください：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinic_booking_db?useSSL=false&serverTimezone=Asia/Tokyo&characterEncoding=UTF-8
spring.datasource.username=root
spring.datasource.password=your_password
```

## 初期データ

セットアップ後、以下の管理者アカウントでログインできます：

- **管理者ID**: `admin`
- **パスワード**: `admin123`

## テーブル構造

### patients（患者）
- patient_id: 患者ID（主キー）
- card_number: 診察券番号（ユニーク）
- name: 氏名
- birth_date: 生年月日
- phone: 電話番号
- password: パスワード（ハッシュ化）
- created_at: 登録日時

### bookings（予約）
- booking_id: 予約ID（主キー）
- patient_id: 患者ID（外部キー）
- booking_date: 診療日
- time_slot: 時間枠
- status: 予約状態（予約済／キャンセル）
- created_at: 作成日時

### business_days（営業日）
- business_date: 営業日（主キー）
- is_open: 予約可否

### admins（管理者）
- admin_id: 管理者ID（主キー）
- admin_id_string: 管理者ID文字列（ユニーク）
- password: パスワード（ハッシュ化）

## トラブルシューティング

### エラー: Access denied for user

データベース接続のユーザー名とパスワードを確認してください。

### エラー: Unknown database

データベースが作成されていない可能性があります。`database/setup.sql`を実行してください。

### エラー: Table already exists

テーブルが既に存在する場合は、`DROP TABLE`で削除してから再実行するか、`CREATE TABLE IF NOT EXISTS`を使用しているため、既存のテーブルはそのまま使用されます。

