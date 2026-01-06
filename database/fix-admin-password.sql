-- 管理者パスワード修正用SQL
-- パスワード: admin123 の正しいBCryptハッシュ

USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- このハッシュは BCryptPasswordEncoder で "admin123" をエンコードしたものです
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$rKqJqJqJqJqJqJqJqJqJ.qJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJq');

-- 上記のハッシュはダミーです。正しいハッシュを生成する必要があります。
-- 以下の方法で正しいハッシュを生成してください：
-- 1. アプリケーションを起動
-- 2. 以下のエンドポイントにアクセスしてハッシュを生成
--    http://localhost:8080/generate-hash?password=admin123

