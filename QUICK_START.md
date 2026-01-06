# クイックスタートガイド

## Eclipseから直接実行（推奨）

Mavenコマンドで問題が発生する場合は、Eclipseから直接実行することをお勧めします。

### 手順

1. **プロジェクトを更新**
   - プロジェクトを右クリック
   - `Maven` > `Update Project...`
   - `Force Update of Snapshots/Releases`にチェック
   - `OK`をクリック

2. **アプリケーションを起動**
   - `AppointmentApplication.java`を開く
   - 右クリック > `Run As` > `Java Application`

   または

   - 右クリック > `Run As` > `Spring Boot App`（Spring Tools 4がインストールされている場合）

3. **起動確認**
   - コンソールに `Started AppointmentApplication` が表示されれば成功
   - ブラウザで http://localhost:8080/ にアクセス

## 実行前の確認事項

### 1. データベース接続設定

`src/main/resources/application.properties`でMySQLのパスワードを設定：

```properties
spring.datasource.password=your_mysql_password
```

### 2. データベースが起動していること

MySQLが起動していることを確認してください。

### 3. プロジェクトのビルドパス

- プロジェクトを右クリック > `Properties` > `Java Build Path`
- `Maven Dependencies`が存在することを確認
- エラーがないことを確認

## トラブルシューティング

### Eclipseで実行できない場合

1. **プロジェクトをクリーン**
   - `Project` > `Clean...`
   - プロジェクトを選択
   - `Clean`をクリック

2. **Mavenプロジェクトを再インポート**
   - プロジェクトを右クリック
   - `Maven` > `Update Project...`
   - `Force Update of Snapshots/Releases`にチェック
   - `OK`をクリック

3. **実行設定を確認**
   - `Run` > `Run Configurations...`
   - `Java Application`で設定を確認
   - メインクラスが `com.unknownclinic.appointment.AppointmentApplication` になっているか確認

### Mavenコマンドで実行する場合

プロジェクトディレクトリで以下を実行：

```powershell
# コンパイル
mvn compile

# パッケージ化
mvn package

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

## ログイン情報

### 管理者アカウント
- URL: http://localhost:8080/admin/login
- 管理者ID: `admin`
- パスワード: `admin123`

### 患者アカウント
- URL: http://localhost:8080/patient/login
- 新規登録からアカウントを作成できます

