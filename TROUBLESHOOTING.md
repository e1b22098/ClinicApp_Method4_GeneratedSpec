# トラブルシューティングガイド

## エラー: Failed to delete target directory

### 原因
`target`ディレクトリが何かのプロセス（IDE、アプリケーションなど）によってロックされている可能性があります。

### 解決方法

#### 方法1: cleanをスキップして実行（推奨）

```powershell
mvn spring-boot:run -DskipTests
```

または、起動スクリプトを使用：

```powershell
.\start-app.ps1
```

#### 方法2: 手動でtargetディレクトリを削除

1. EclipseなどのIDEを閉じる
2. 実行中のアプリケーションがあれば停止
3. 手動で`target`ディレクトリを削除
4. 再度実行：

```powershell
mvn clean spring-boot:run
```

#### 方法3: パッケージ化してから実行

```powershell
# cleanをスキップしてパッケージ化
mvn package -DskipTests

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

## エラー: No plugin found for prefix 'spring-boot'

### 原因
MavenがSpring Bootプラグインを見つけられていません。

### 解決方法

1. `pom.xml`が正しいディレクトリにあるか確認
2. Mavenのリポジトリを更新：

```powershell
mvn dependency:resolve
```

3. 再度実行：

```powershell
mvn spring-boot:run
```

## エラー: ClassNotFoundException

### 解決方法

```powershell
# クリーンビルド（targetが削除できない場合はスキップ）
mvn compile
mvn spring-boot:run
```

## データベース接続エラー

### 確認事項

1. MySQLが起動しているか
2. `application.properties`の設定：
   ```properties
   spring.datasource.password=your_password
   ```
3. データベースが存在するか：
   ```powershell
   mysql -u root -p -e "SHOW DATABASES LIKE 'clinic_booking_db';"
   ```

## ポート8080が使用中

### 解決方法

`application.properties`でポートを変更：

```properties
server.port=8081
```

## その他の問題

### Mavenのキャッシュをクリア

```powershell
mvn dependency:purge-local-repository
```

### プロジェクトを再インポート（Eclipseの場合）

1. プロジェクトを右クリック
2. `Maven` > `Update Project`
3. `Force Update of Snapshots/Releases`にチェック
4. `OK`をクリック

