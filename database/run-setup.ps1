# PowerShell用データベースセットアップスクリプト
# 使用方法: .\database\run-setup.ps1

# スクリプトのディレクトリを取得
$scriptDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$setupSqlPath = Join-Path $scriptDir "setup.sql"

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "データベースセットアップ" -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "SQLファイル: $setupSqlPath" -ForegroundColor Gray
Write-Host ""
Write-Host "MySQLのrootパスワードを入力してください:" -ForegroundColor Yellow
Write-Host ""

# PowerShellでは < リダイレクションが使えないため、Get-Contentとパイプを使用
Get-Content $setupSqlPath | mysql -u root -p

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "============================================" -ForegroundColor Green
    Write-Host "データベースセットアップが完了しました！" -ForegroundColor Green
    Write-Host "============================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "管理者アカウント:" -ForegroundColor Cyan
    Write-Host "  管理者ID: admin" -ForegroundColor White
    Write-Host "  パスワード: admin123" -ForegroundColor White
    Write-Host ""
} else {
    Write-Host ""
    Write-Host "エラー: データベースセットアップ中にエラーが発生しました" -ForegroundColor Red
}

