# Visual Studio Codeでのセットアップと実行方法

## 必要な拡張機能

### 1. Java Extension Pack（推奨）

1. `Ctrl+Shift+X` で拡張機能を開く
2. 「Java Extension Pack」を検索してインストール
   - これには以下が含まれます：
     - Language Support for Java
     - Debugger for Java
     - Test Runner for Java
     - Maven for Java
     - Project Manager for Java

### 2. Maven for Java（個別インストールも可能）

1. `Ctrl+Shift+X` で拡張機能を開く
2. 「Maven for Java」を検索してインストール

## アプリケーションの起動方法

### 方法1: ターミナルから実行（推奨）

1. `Ctrl+`` (バッククォート) でターミナルを開く
2. 以下のコマンドを実行：

```powershell
mvn spring-boot:run
```

### 方法2: Java拡張機能を使用

1. `AppointmentApplication.java`を開く
2. `main`メソッドの上に表示される「Run」リンクをクリック
   - または、`F5`キーを押す

### 方法3: 実行設定を作成

1. `.vscode`フォルダを作成（プロジェクトルートに）
2. `.vscode/launch.json`を作成：

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Spring Boot App",
            "request": "launch",
            "mainClass": "com.unknownclinic.appointment.AppointmentApplication",
            "projectName": "appointment",
            "args": "",
            "envFile": "${workspaceFolder}/.env"
        }
    ]
}
```

3. `F5`キーで実行

## Mavenコマンドの実行

### ターミナルから実行

VSCodeの統合ターミナル（`Ctrl+``）で以下を実行：

```powershell
# コンパイル
mvn compile

# パッケージ化
mvn package

# アプリケーション起動
mvn spring-boot:run

# テスト実行
mvn test
```

### Maven拡張機能を使用

1. `Ctrl+Shift+P` でコマンドパレットを開く
2. 「Maven: Execute Commands」を選択
3. 実行したいコマンドを選択

## 実行前の確認事項

### 1. データベース接続設定

`src/main/resources/application.properties`でMySQLのパスワードを設定：

```properties
spring.datasource.password=your_mysql_password
```

### 2. データベースが起動していること

MySQLが起動していることを確認してください。

## トラブルシューティング

### Mavenコマンドが見つからない

1. Mavenがインストールされているか確認：
   ```powershell
   mvn --version
   ```

2. PATH環境変数にMavenが追加されているか確認

### Java Extension Packがインストールされていない

1. `Ctrl+Shift+X` で拡張機能を開く
2. 「Java Extension Pack」を検索してインストール
3. VSCodeを再起動

### クラスが見つからないエラー

1. ターミナルで以下を実行：
   ```powershell
   mvn clean compile
   ```

2. 再度実行：
   ```powershell
   mvn spring-boot:run
   ```

## ログイン情報

起動後、以下のURLでアクセス：

- **管理者ログイン**: http://localhost:8080/admin/login
  - 管理者ID: `admin`
  - パスワード: `admin123`

- **患者ログイン**: http://localhost:8080/patient/login

