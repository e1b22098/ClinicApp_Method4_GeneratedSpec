# データベースセットアップスクリプト (PowerShell)
# 使用方法: .\database\setup.ps1

# エンコーディングをUTF-8に設定
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$OutputEncoding = [System.Text.Encoding]::UTF8

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "病院診療予約管理システム データベースセットアップ" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# MySQLのパスを確認
$mysqlPath = "mysql"
try {
    $mysqlVersion = & $mysqlPath --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "MySQLが見つかりました: $mysqlVersion" -ForegroundColor Green
    } else {
        throw "MySQLコマンドの実行に失敗しました"
    }
} catch {
    Write-Host "エラー: MySQLが見つかりません。MySQLがインストールされ、PATHに追加されていることを確認してください。" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "データベースセットアップを開始します..." -ForegroundColor Yellow
Write-Host ""

# 現在のディレクトリを取得
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$setupSqlPath = Join-Path $scriptDir "setup.sql"

# SQLファイルの存在確認
if (-not (Test-Path $setupSqlPath)) {
    Write-Host "エラー: setup.sqlファイルが見つかりません: $setupSqlPath" -ForegroundColor Red
    exit 1
}

Write-Host "SQLファイル: $setupSqlPath" -ForegroundColor Gray
Write-Host ""

# MySQLに接続してSQLを実行
Write-Host "MySQLのrootパスワードを入力してください:" -ForegroundColor Yellow
$password = Read-Host -AsSecureString
$BSTR = [System.Runtime.InteropServices.Marshal]::SecureStringToBSTR($password)
$passwordPlain = [System.Runtime.InteropServices.Marshal]::PtrToStringAuto($BSTR)
[System.Runtime.InteropServices.Marshal]::ZeroFreeBSTR($BSTR)

Write-Host ""
Write-Host "データベースを作成しています..." -ForegroundColor Yellow

try {
    # SQLファイルを実行
    $sqlContent = Get-Content $setupSqlPath -Raw -Encoding UTF8
    $sqlContent | & $mysqlPath -u root -p"$passwordPlain" 2>&1 | Out-String
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host ""
        Write-Host "============================================" -ForegroundColor Green
        Write-Host "データベースセットアップが完了しました！" -ForegroundColor Green
        Write-Host "============================================" -ForegroundColor Green
        Write-Host ""
        Write-Host "管理者アカウント情報:" -ForegroundColor Cyan
        Write-Host "  管理者ID: admin" -ForegroundColor White
        Write-Host "  パスワード: admin123" -ForegroundColor White
        Write-Host ""
        Write-Host "次のステップ:" -ForegroundColor Cyan
        Write-Host "  1. application.propertiesでデータベース接続情報を確認" -ForegroundColor White
        Write-Host "  2. アプリケーションを起動: mvn spring-boot:run" -ForegroundColor White
        Write-Host ""
    } else {
        Write-Host ""
        Write-Host "エラー: データベースセットアップ中にエラーが発生しました。" -ForegroundColor Red
        Write-Host "エラーメッセージを確認してください。" -ForegroundColor Red
        exit 1
    }
} catch {
    Write-Host ""
    $errorMsg = $_.Exception.Message
    Write-Host "エラー: $errorMsg" -ForegroundColor Red
    exit 1
} finally {
    # パスワードをクリア
    $passwordPlain = $null
    $password = $null
}
