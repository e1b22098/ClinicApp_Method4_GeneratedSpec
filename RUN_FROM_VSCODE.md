# VSCodeからアプリケーションを実行する方法

## 問題
JARファイルから実行している場合、ソースファイルの変更が反映されません。
VSCodeから直接実行することで、最新のソースコードが使用されます。

## 解決方法

### ステップ1: 実行中のアプリケーションを停止

1. **ターミナルで実行中のJARを停止**
   - `Ctrl+C`を押す
   - または、以下のコマンドでJavaプロセスを停止：
     ```powershell
     Get-Process -Name java -ErrorAction SilentlyContinue | Stop-Process -Force
     ```

### ステップ2: VSCodeから実行

1. **`AppointmentApplication.java`を開く**
   - ファイルパス: `src/main/java/com/unknownclinic/appointment/AppointmentApplication.java`

2. **「Run」ボタンをクリック**
   - ファイルの上部に「Run」ボタンが表示されます
   - または、`F5`キーを押す
   - または、右クリックして「Run Java」を選択

3. **実行の確認**
   - ターミナル（またはデバッグコンソール）に起動ログが表示されます
   - `Started AppointmentApplication`と表示されれば成功です

### ステップ3: ブラウザで確認

1. **管理者ログイン**
   - URL: http://localhost:8080/admin/login
   - 管理者ID: `admin`
   - パスワード: `admin123`

2. **予約状況ページ**
   - ログイン後、http://localhost:8080/admin/bookings にアクセス
   - エラーが解消されていることを確認

## メリット

- ✅ ソースファイルの変更が即座に反映される
- ✅ テンプレートの変更も即座に反映される
- ✅ デバッグが容易
- ✅ 再ビルドが不要

## 注意

- VSCodeから実行する場合、Java拡張機能が必要です
- 初回実行時は、依存関係のダウンロードに時間がかかる場合があります

