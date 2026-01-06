# Spring Bootアプリケーション実行スクリプト
# ターミナルから直接実行する場合に使用

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "Spring Bootアプリケーションを起動します..." -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# 既存のプロセスを確認
$existingProcess = Get-Process -Name java -ErrorAction SilentlyContinue | Where-Object { $_.MainWindowTitle -like "*AppointmentApplication*" -or $_.CommandLine -like "*AppointmentApplication*" }
if ($existingProcess) {
    Write-Host "既存のアプリケーションプロセスが見つかりました。" -ForegroundColor Yellow
    Write-Host "プロセスID: $($existingProcess.Id)" -ForegroundColor Yellow
    Write-Host ""
    $response = Read-Host "既存のプロセスを停止して再起動しますか？ (y/n)"
    if ($response -eq "y" -or $response -eq "Y") {
        Write-Host "プロセスを停止しています..." -ForegroundColor Yellow
        Stop-Process -Id $existingProcess.Id -Force
        Start-Sleep -Seconds 2
    } else {
        Write-Host "既存のプロセスをそのまま使用します。" -ForegroundColor Green
        exit 0
    }
}

# Mavenでアプリケーションを起動
Write-Host "Mavenでアプリケーションを起動しています..." -ForegroundColor Green
Write-Host "停止するには Ctrl+C を押してください" -ForegroundColor Yellow
Write-Host ""

mvn spring-boot:run

