# データベースセットアップ確認方法

## セットアップ完了の確認

ターミナルの出力に `message` と `admin_info` が表示されていれば、セットアップは正常に完了しています。

文字化け（`????????`）は表示の問題で、データベース自体は正常に作成されています。

## 確認方法

### 方法1: 確認用SQLスクリプトを実行

```powershell
Get-Content .\database\check-setup.sql -Raw -Encoding UTF8 | mysql -u root -p
```

### 方法2: 個別に確認

#### テーブル一覧の確認
```powershell
mysql -u root -p -e "USE clinic_booking_db; SHOW TABLES;"
```

以下の4つのテーブルが表示されればOK:
- `admins`
- `bookings`
- `business_days`
- `patients`

#### 管理者アカウントの確認
```powershell
mysql -u root -p -e "USE clinic_booking_db; SELECT admin_id_string FROM admins;"
```

`admin` が表示されればOKです。

#### 営業日データの確認
```powershell
mysql -u root -p -e "USE clinic_booking_db; SELECT COUNT(*) FROM business_days;"
```

31件（今日から30日後まで）が表示されればOKです。

#### テーブル構造の確認
```powershell
mysql -u root -p -e "USE clinic_booking_db; DESCRIBE business_days;"
```

`is_open` カラムが表示されればOKです。

## 次のステップ

セットアップが完了したら：

1. **アプリケーション設定の確認**
   - `src/main/resources/application.properties` でデータベースパスワードを設定
   ```properties
   spring.datasource.password=your_mysql_password
   ```

2. **アプリケーションの起動**
   ```bash
   mvn spring-boot:run
   ```

3. **ブラウザでアクセス**
   - トップページ: http://localhost:8080/
   - 管理者ログイン: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

## トラブルシューティング

### テーブルが表示されない場合

データベースが正しく作成されていない可能性があります。再度セットアップを実行してください：

```powershell
Get-Content .\database\setup.sql -Raw -Encoding UTF8 | mysql -u root -p
```

### 文字化けについて

PowerShellの文字エンコーディングの問題です。データベース自体は正常に作成されています。MySQL Workbenchなどで確認すると、正しく表示されます。

