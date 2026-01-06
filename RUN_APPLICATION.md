# アプリケーション起動方法

## 起動前の確認

1. **データベースがセットアップされていること**
   - `database/setup.sql`が実行済みであること
   - データベース `clinic_booking_db` が存在すること

2. **application.propertiesの設定**
   - `src/main/resources/application.properties`でMySQLのパスワードを設定
   ```properties
   spring.datasource.password=your_mysql_password
   ```

## 起動方法

### 方法1: Mavenで直接起動（推奨）

```bash
mvn clean spring-boot:run
```

### 方法2: パッケージ化してから起動

```bash
# パッケージ化
mvn clean package

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

### 方法3: Eclipseから起動

1. `AppointmentApplication.java`を右クリック
2. `Run As` > `Java Application`を選択

## トラブルシューティング

### エラー: ClassNotFoundException

以下のコマンドでクリーンビルドを実行：

```bash
mvn clean install
mvn spring-boot:run
```

### エラー: データベース接続エラー

1. MySQLが起動しているか確認
2. `application.properties`の接続情報を確認
3. データベースが存在するか確認：
   ```bash
   mysql -u root -p -e "SHOW DATABASES LIKE 'clinic_booking_db';"
   ```

### エラー: ポート8080が使用中

`application.properties`でポートを変更：

```properties
server.port=8081
```

## 起動後の確認

アプリケーションが正常に起動すると、以下のURLにアクセスできます：

- トップページ: http://localhost:8080/
- 患者ログイン: http://localhost:8080/patient/login
- 管理者ログイン: http://localhost:8080/admin/login
  - 管理者ID: `admin`
  - パスワード: `admin123`

## ログの確認

起動時のログで以下を確認：

- `Started AppointmentApplication` が表示されれば起動成功
- データベース接続エラーがないか確認

