# PowerShellでのデータベースセットアップ方法

## 問題

PowerShellでは、`<` リダイレクション演算子がサポートされていません。
そのため、`mysql -u root -p < setup.sql` というコマンドはエラーになります。

## 解決方法

### 方法1: Get-Contentとパイプを使用（推奨）

```powershell
cd database
Get-Content setup.sql | mysql -u root -p
```

### 方法2: スクリプトを実行

```powershell
.\database\run-setup.ps1
```

### 方法3: フルパスを指定

```powershell
Get-Content .\database\setup.sql | mysql -u root -p
```

## コマンドプロンプト（cmd）を使用する場合

コマンドプロンプトでは `<` リダイレクションが使えます：

```cmd
cd database
mysql -u root -p < setup.sql
```

## MySQL Workbenchを使用する場合

1. MySQL Workbenchを起動
2. データベースに接続
3. File > Open SQL Script で `database/setup.sql` を開く
4. 実行ボタンをクリック（または Ctrl+Shift+Enter）

## 実行例

```powershell
# プロジェクトルートから実行
PS C:\...\ClinicApp_Method4_GeneratedSpec> Get-Content .\database\setup.sql | mysql -u root -p
Enter password: ****
```

パスワードを入力すると、データベースが作成されます。

