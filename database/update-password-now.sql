-- 管理者パスワード更新用SQL
-- PasswordHashUtil.javaで生成したハッシュを使用してください

USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- パスワード: admin123
-- 注意: 以下のハッシュはプレースホルダーです
-- PasswordHashUtil.javaを実行して、実際のハッシュを生成してください

INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', 'ここにPasswordHashUtil.javaで生成したハッシュを貼り付けてください');

-- 確認
SELECT admin_id_string, LENGTH(password) AS password_length FROM admins;
