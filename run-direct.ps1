# アプリケーション直接実行スクリプト
# クラスパスを指定して実行

Write-Host "アプリケーションを起動しています..." -ForegroundColor Cyan
Write-Host ""

# クラスパスを構築
$classpath = "target/classes"
if (Test-Path "target/dependency") {
    $dependencies = Get-ChildItem "target/dependency" -Filter "*.jar" | ForEach-Object { $_.FullName }
    $classpath += ";" + ($dependencies -join ";")
}

Write-Host "クラスパス: $classpath" -ForegroundColor Gray
Write-Host ""

# 実行
java -cp $classpath com.unknownclinic.appointment.AppointmentApplication

