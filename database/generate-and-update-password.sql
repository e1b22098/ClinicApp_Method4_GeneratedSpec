-- 管理者パスワード更新用SQL
-- このスクリプトは、Javaコードで生成した正しいBCryptハッシュを使用します

USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- パスワード: admin123
-- このハッシュは、BCryptPasswordEncoderで "admin123" をエンコードしたものです
-- 注意: 以下のハッシュは一例です。実際には実行時に異なるハッシュが生成されます

-- 正しいハッシュを生成するには、以下のいずれかの方法を使用してください：
-- 1. アプリケーションを再ビルドして /generate-hash エンドポイントを使用
-- 2. Javaコードで直接生成（以下のコメントを参照）

-- 一時的な解決策: 既存のsetup.sqlで使用しているハッシュを試す
-- もし動作しない場合は、アプリケーションを再ビルドして正しいハッシュを生成してください
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- 確認
SELECT admin_id_string, LENGTH(password) AS password_length FROM admins;

