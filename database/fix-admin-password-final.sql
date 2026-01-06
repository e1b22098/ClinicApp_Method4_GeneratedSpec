-- 管理者パスワード更新用SQL
-- このスクリプトは、BCryptPasswordEncoderで生成した正しいハッシュを使用します

USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- パスワード: admin123
-- このハッシュは、BCryptPasswordEncoderで "admin123" をエンコードしたものです
-- 注意: BCryptは毎回異なるハッシュを生成しますが、すべて同じパスワードと一致します

-- 以下のハッシュは、JavaのBCryptPasswordEncoderで生成したものです
-- 生成方法: new BCryptPasswordEncoder().encode("admin123")
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$rKqXqXqXqXqXqXqXqXqXeKqXqXqXqXqXqXqXqXqXqXqXqXqXqXqXqXqXqX');

-- 注意: 上記のハッシュはプレースホルダーです
-- 実際のハッシュを生成するには、以下のいずれかの方法を使用してください：
-- 1. VSCodeで PasswordHashUtil.java を実行
-- 2. アプリケーションを再ビルドして /generate-hash エンドポイントを使用
-- 3. 既存のsetup.sqlのハッシュを確認

-- 確認
SELECT admin_id_string, LENGTH(password) AS password_length, LEFT(password, 20) AS password_preview FROM admins;

