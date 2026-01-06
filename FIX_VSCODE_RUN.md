# VSCodeでの実行問題の解決方法

## 問題

VSCodeから`AppointmentApplication`を実行しようとすると、`ClassNotFoundException`が発生します。

## 解決方法

### 方法1: Java拡張機能のリロード

1. `Ctrl+Shift+P`でコマンドパレットを開く
2. 「Java: Clean Java Language Server Workspace」を選択
3. VSCodeを再起動
4. 再度実行を試す

### 方法2: Mavenプロジェクトとして認識させる

1. `Ctrl+Shift+P`でコマンドパレットを開く
2. 「Java: Reload Projects」を選択
3. プロジェクトがMavenプロジェクトとして認識されるまで待つ
4. 再度実行を試す

### 方法3: ターミナルから直接実行

VSCodeの統合ターミナル（`Ctrl+``）で：

```powershell
# コンパイル
mvn compile

# 実行（クラスパスを指定）
java -cp "target/classes;target/dependency/*" com.unknownclinic.appointment.AppointmentApplication
```

### 方法4: パッケージ化してから実行

```powershell
# パッケージ化
mvn package -DskipTests

# JARファイルを実行
java -jar target/appointment-1.0.0.jar
```

## 確認事項

1. **Java Extension Packがインストールされているか**
   - `Ctrl+Shift+X`で拡張機能を開く
   - 「Java Extension Pack」がインストールされているか確認

2. **Mavenが正しく認識されているか**
   - `pom.xml`がプロジェクトルートにあるか確認
   - VSCodeのステータスバーに「Java」と表示されているか確認

3. **クラスファイルが存在するか**
   - `target/classes/com/unknownclinic/appointment/AppointmentApplication.class`が存在するか確認

## 推奨される手順

1. **Java Extension Packをインストール**（まだの場合）
2. **プロジェクトをリロード**: `Ctrl+Shift+P` > 「Java: Reload Projects」
3. **再度実行を試す**: `AppointmentApplication.java`を開いて「Run」ボタンをクリック

## それでも動作しない場合

ターミナルから直接実行する方法（方法3または方法4）を使用してください。

