-- 管理者パスワード更新用SQL
-- パスワード: admin123 の新しいBCryptハッシュを生成して更新

USE clinic_booking_db;

-- 既存のパスワードを更新
-- 注意: このハッシュは実行時に生成されるため、PasswordHashGenerator.javaを実行して新しいハッシュを取得してください

-- 一時的な解決策: 既存のハッシュを削除して再作成
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいハッシュを生成するには、PasswordHashGenerator.javaを実行してください
-- その後、以下のSQLで更新:
-- UPDATE admins SET password = '生成されたハッシュ' WHERE admin_id_string = 'admin';

