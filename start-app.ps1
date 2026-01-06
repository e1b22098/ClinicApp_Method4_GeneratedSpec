# アプリケーション起動スクリプト
# cleanをスキップして直接起動

Write-Host "アプリケーションを起動します..." -ForegroundColor Cyan
Write-Host ""

# cleanをスキップして直接実行
mvn spring-boot:run -DskipTests

