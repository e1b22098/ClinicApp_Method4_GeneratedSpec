-- データベースセットアップ確認用SQL

USE clinic_booking_db;

-- テーブル一覧の確認
SHOW TABLES;

-- 各テーブルの構造確認
DESCRIBE patients;
DESCRIBE bookings;
DESCRIBE business_days;
DESCRIBE admins;

-- 初期データの確認
SELECT '管理者アカウント' AS info;
SELECT admin_id_string, LENGTH(password) AS password_length FROM admins;

SELECT '営業日データ' AS info;
SELECT COUNT(*) AS total_days, 
       SUM(CASE WHEN is_open = 1 THEN 1 ELSE 0 END) AS open_days,
       SUM(CASE WHEN is_open = 0 THEN 1 ELSE 0 END) AS closed_days
FROM business_days;

SELECT '営業日一覧（最初の5件）' AS info;
SELECT business_date, is_open FROM business_days ORDER BY business_date LIMIT 5;

