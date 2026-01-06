# アプリケーション実行の簡単な方法

## VSCodeから実行できない場合

VSCodeのJava拡張機能で問題が発生する場合は、以下の方法を使用してください。

## 方法1: ターミナルから直接実行（推奨）

VSCodeの統合ターミナル（`Ctrl+``）で：

```powershell
# スクリプトを実行
.\run-direct.ps1
```

## 方法2: 手動でクラスパスを指定

```powershell
# 依存関係をダウンロード（初回のみ）
mvn dependency:copy-dependencies

# 実行
java -cp "target/classes;target/dependency/*" com.unknownclinic.appointment.AppointmentApplication
```

## 方法3: Mavenで実行

```powershell
mvn spring-boot:run
```

## 方法4: パッケージ化してから実行

```powershell
# パッケージ化
mvn package -DskipTests

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

## パスワードハッシュの生成

アプリケーションが起動したら：

1. **ブラウザでアクセス**:
   ```
   http://localhost:8080/generate-hash?password=admin123
   ```

2. **表示されたSQLを実行**してデータベースを更新

3. **再度ログイン**:
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

## トラブルシューティング

### 依存関係が見つからない

```powershell
mvn dependency:copy-dependencies
```

### クラスが見つからない

```powershell
mvn compile
```

### ポート8080が使用中

`application.properties`でポートを変更：
```properties
server.port=8081
```

