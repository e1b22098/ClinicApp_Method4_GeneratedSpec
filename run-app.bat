@echo off
REM アプリケーション起動スクリプト

echo アプリケーションを起動しています...
echo.

REM プロジェクトディレクトリに移動
cd /d "%~dp0"

REM Mavenでパッケージ化してから実行
call mvn package -DskipTests
if %ERRORLEVEL% NEQ 0 (
    echo エラー: パッケージ化に失敗しました
    pause
    exit /b 1
)

REM JARファイルを実行
java -jar target\appointment-1.0.0.jar

pause

