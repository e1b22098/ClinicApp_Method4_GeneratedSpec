@echo off
REM データベースセットアップスクリプト (Windows Batch)
REM 使用方法: database\setup.bat

echo ============================================
echo 病院診療予約管理システム データベースセットアップ
echo ============================================
echo.

REM 現在のディレクトリを取得
set SCRIPT_DIR=%~dp0
set SETUP_SQL=%SCRIPT_DIR%setup.sql

REM SQLファイルの存在確認
if not exist "%SETUP_SQL%" (
    echo エラー: setup.sqlファイルが見つかりません: %SETUP_SQL%
    pause
    exit /b 1
)

echo SQLファイル: %SETUP_SQL%
echo.
echo MySQLのrootパスワードを入力してください:
echo.

REM MySQLに接続してSQLを実行
mysql -u root -p < "%SETUP_SQL%"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ============================================
    echo データベースセットアップが完了しました！
    echo ============================================
    echo.
    echo 管理者アカウント情報:
    echo   管理者ID: admin
    echo   パスワード: admin123
    echo.
    echo 次のステップ:
    echo   1. application.propertiesでデータベース接続情報を確認
    echo   2. アプリケーションを起動: mvn spring-boot:run
    echo.
) else (
    echo.
    echo エラー: データベースセットアップ中にエラーが発生しました。
    echo エラーメッセージを確認してください。
)

pause

