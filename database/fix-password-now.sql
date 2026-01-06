-- 管理者パスワードを更新（確実に実行するため）

USE clinic_booking_db;

-- 既存の管理者を完全に削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- パスワード: admin123
-- ハッシュ: $2a$10$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW');

-- 確認クエリ
SELECT 
    admin_id_string, 
    LENGTH(password) AS password_length,
    LEFT(password, 30) AS password_preview,
    CASE 
        WHEN password LIKE '$2a$10$%' THEN 'BCrypt形式: OK'
        ELSE 'BCrypt形式: NG'
    END AS hash_format
FROM admins 
WHERE admin_id_string = 'admin';

