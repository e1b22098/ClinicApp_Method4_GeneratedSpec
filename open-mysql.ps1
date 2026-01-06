# MySQLコマンドラインを開くスクリプト

Write-Host "============================================" -ForegroundColor Cyan
Write-Host "MySQLコマンドラインを開きます..." -ForegroundColor Cyan
Write-Host "============================================" -ForegroundColor Cyan
Write-Host ""

# MySQLコマンドのパスを確認
$mysqlPath = Get-Command mysql -ErrorAction SilentlyContinue

if ($mysqlPath) {
    Write-Host "MySQLが見つかりました: $($mysqlPath.Source)" -ForegroundColor Green
    Write-Host ""
    Write-Host "接続中..." -ForegroundColor Yellow
    Write-Host "パスワードを入力してください（通常は 1126）" -ForegroundColor Yellow
    Write-Host ""
    
    # MySQLに接続
    mysql -u root -p
} else {
    Write-Host "エラー: MySQLコマンドが見つかりません。" -ForegroundColor Red
    Write-Host ""
    Write-Host "以下のいずれかの方法を試してください：" -ForegroundColor Yellow
    Write-Host "1. MySQLがインストールされているか確認" -ForegroundColor White
    Write-Host "2. PATH環境変数にMySQLのbinディレクトリが追加されているか確認" -ForegroundColor White
    Write-Host "3. MySQL Workbenchを使用" -ForegroundColor White
    Write-Host ""
    Write-Host "一般的なMySQLのインストール場所：" -ForegroundColor Yellow
    Write-Host "  C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -ForegroundColor White
    Write-Host "  C:\Program Files\MySQL\MySQL Server 8.1\bin\mysql.exe" -ForegroundColor White
    Write-Host "  C:\xampp\mysql\bin\mysql.exe" -ForegroundColor White
    Write-Host ""
    
    # 一般的なパスを試す
    $commonPaths = @(
        "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe",
        "C:\Program Files\MySQL\MySQL Server 8.1\bin\mysql.exe",
        "C:\Program Files\MySQL\MySQL Server 5.7\bin\mysql.exe",
        "C:\xampp\mysql\bin\mysql.exe",
        "C:\wamp\bin\mysql\mysql8.0.xx\bin\mysql.exe"
    )
    
    Write-Host "一般的なパスを確認中..." -ForegroundColor Yellow
    foreach ($path in $commonPaths) {
        if (Test-Path $path) {
            Write-Host "見つかりました: $path" -ForegroundColor Green
            Write-Host ""
            Write-Host "接続中..." -ForegroundColor Yellow
            & $path -u root -p
            break
        }
    }
}

