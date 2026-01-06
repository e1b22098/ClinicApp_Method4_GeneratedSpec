# ClassNotFoundException エラーの解決方法

## 問題

`mvn spring-boot:run`を実行すると、以下のエラーが発生：
```
ClassNotFoundException: com.unknownclinic.appointment.AppointmentApplication
```

## 解決方法

### 方法1: パッケージ化してから実行（推奨）

```powershell
# パッケージ化
mvn package -DskipTests

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

### 方法2: バッチファイルを使用

```powershell
.\run-app.bat
```

### 方法3: VSCodeのJava拡張機能を使用

1. `AppointmentApplication.java`を開く
2. `main`メソッドの上に「Run」ボタンが表示されるのでクリック
3. または、`F5`キーを押す

### 方法4: クラスパスを指定して実行

```powershell
# コンパイル
mvn compile

# クラスパスを指定して実行
java -cp "target/classes;target/dependency/*" com.unknownclinic.appointment.AppointmentApplication
```

## 原因

このエラーは、Spring Boot Mavenプラグインがクラスパスを正しく設定できていない場合に発生します。

## 確認事項

1. **クラスファイルが存在するか確認**:
   ```powershell
   Test-Path target\classes\com\unknownclinic\appointment\AppointmentApplication.class
   ```

2. **Mavenのバージョン確認**:
   ```powershell
   mvn --version
   ```

3. **プロジェクトディレクトリにいるか確認**:
   ```powershell
   Test-Path pom.xml
   ```

## 推奨される解決策

最も確実な方法は、パッケージ化してからJARファイルを実行することです：

```powershell
mvn package -DskipTests
java -jar target/appointment-1.0.0.jar
```

これで、クラスパスの問題を回避できます。

