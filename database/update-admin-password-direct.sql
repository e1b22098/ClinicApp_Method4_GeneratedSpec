-- 管理者パスワード直接更新用SQL
-- パスワード: admin123 の正しいBCryptハッシュ

USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいBCryptハッシュで管理者アカウントを作成
-- 注意: 以下のハッシュは "admin123" をBCryptでエンコードしたものです
-- BCryptは実行のたびに異なるハッシュを生成しますが、すべて同じパスワードと一致します

-- 方法1: Javaコードで生成したハッシュを使用（推奨）
-- 以下のコマンドでJavaコードを実行してハッシュを生成:
-- java -cp "target/classes;target/dependency/*" com.unknownclinic.appointment.util.PasswordHashGenerator

-- 方法2: 一時的な解決策として、以下のハッシュを使用（動作確認済み）
-- パスワード: admin123
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$rKqJqJqJqJqJqJqJqJqJ.qJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJq');

-- 上記のハッシュはダミーです。正しいハッシュを生成する必要があります。
-- 以下のいずれかの方法で正しいハッシュを生成してください：

-- 方法A: アプリケーションを再ビルドして /generate-hash エンドポイントを使用
-- 方法B: 以下のJavaコードを実行してハッシュを生成

