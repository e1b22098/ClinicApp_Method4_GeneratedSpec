# Eclipseでのセットアップ手順

## pom.xml変更後の対応

`pom.xml`を変更した後は、以下の手順でMavenプロジェクトを更新してください。

### 方法1: プロジェクトを右クリック（推奨）

1. プロジェクトエクスプローラーでプロジェクト（`appointment`）を右クリック
2. `Maven` > `Update Project...` を選択
3. プロジェクトにチェックが入っていることを確認
4. `Force Update of Snapshots/Releases` にチェックを入れる（オプション）
5. `OK` をクリック

### 方法2: プロジェクトをリフレッシュ

1. プロジェクトを右クリック
2. `Refresh` (F5) を選択

### 方法3: Mavenのリロード

1. `pom.xml`を開く
2. エディタ上部の警告メッセージをクリック
3. `Reload project` を選択

## プロジェクトのインポート（初回のみ）

### 既存のMavenプロジェクトとしてインポート

1. `File` > `Import...` を選択
2. `Maven` > `Existing Maven Projects` を選択
3. `Next` をクリック
4. `Browse...` でプロジェクトのルートディレクトリを選択
5. `pom.xml`が表示されることを確認
6. `Finish` をクリック

## アプリケーションの起動

### 方法1: Javaアプリケーションとして実行

1. `AppointmentApplication.java`を開く
2. 右クリック > `Run As` > `Java Application`

### 方法2: Spring Bootアプリとして実行

1. `AppointmentApplication.java`を開く
2. 右クリック > `Run As` > `Spring Boot App`

### 方法3: 実行設定を作成

1. `Run` > `Run Configurations...`
2. `Java Application`を右クリック > `New Configuration`
3. 以下の設定を行う：
   - Name: `AppointmentApplication`
   - Project: `appointment`
   - Main class: `com.unknownclinic.appointment.AppointmentApplication`
4. `Apply` > `Run`

## トラブルシューティング

### エラー: Build path errors

1. プロジェクトを右クリック
2. `Maven` > `Update Project...`
3. `Force Update of Snapshots/Releases` にチェック
4. `OK` をクリック

### エラー: 依存関係が見つからない

1. プロジェクトを右クリック
2. `Maven` > `Update Project...`
3. `Force Update of Snapshots/Releases` にチェック
4. `OK` をクリック

または、Mavenの依存関係を再ダウンロード：

1. プロジェクトを右クリック
2. `Maven` > `Reload Projects`

### エラー: クラスが見つからない

1. プロジェクトを右クリック
2. `Build Path` > `Configure Build Path...`
3. `Libraries`タブで、不足しているライブラリがないか確認
4. `Maven Dependencies`が存在することを確認

### エラー: データベース接続エラー

1. `src/main/resources/application.properties`を開く
2. MySQLのパスワードを設定：
   ```properties
   spring.datasource.password=your_password
   ```

## 推奨設定

### Javaバージョンの確認

1. プロジェクトを右クリック
2. `Properties` > `Java Build Path` > `Libraries`
3. `JRE System Library`がJava 17になっているか確認

### 文字エンコーディングの設定

1. プロジェクトを右クリック
2. `Properties` > `Resource`
3. `Text file encoding`を`UTF-8`に設定

### Maven設定の確認

1. `Window` > `Preferences` > `Maven`
2. `User Settings`でMavenの設定ファイルを確認

