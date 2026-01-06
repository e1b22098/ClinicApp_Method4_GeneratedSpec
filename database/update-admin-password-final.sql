-- 管理者パスワード更新SQL
-- 生成されたハッシュを使用してパスワードを更新

USE clinic_booking_db;

UPDATE admins SET password = '$2a$10$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW' WHERE admin_id_string = 'admin';

-- 確認
SELECT admin_id_string, LENGTH(password) AS password_length, LEFT(password, 30) AS password_preview FROM admins WHERE admin_id_string = 'admin';

