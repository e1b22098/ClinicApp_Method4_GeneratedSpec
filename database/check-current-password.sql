-- 現在の管理者パスワードハッシュを確認

USE clinic_booking_db;

SELECT 
    admin_id_string, 
    password,
    LENGTH(password) AS password_length,
    LEFT(password, 30) AS password_preview
FROM admins 
WHERE admin_id_string = 'admin';

