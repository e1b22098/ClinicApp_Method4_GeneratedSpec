-- 管理者アカウント確認用SQL

USE clinic_booking_db;

-- 管理者アカウントの確認
SELECT admin_id_string, 
       LENGTH(password) AS password_length,
       LEFT(password, 10) AS password_prefix
FROM admins;

-- 管理者アカウントが存在しない場合は作成
-- パスワード: admin123 のBCryptハッシュ
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy')
ON DUPLICATE KEY UPDATE password = VALUES(password);

-- 確認
SELECT admin_id_string FROM admins WHERE admin_id_string = 'admin';

