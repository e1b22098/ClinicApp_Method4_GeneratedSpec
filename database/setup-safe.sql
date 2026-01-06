-- ============================================
-- 病院診療予約管理システム データベースセットアップ（安全版）
-- PowerShellでの$記号の問題を回避
-- ============================================

-- データベースの作成
CREATE DATABASE IF NOT EXISTS clinic_booking_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

-- データベースの選択
USE clinic_booking_db;

-- ============================================
-- テーブルの作成
-- ============================================

-- 患者テーブル
CREATE TABLE IF NOT EXISTS patients (
    patient_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    card_number VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    birth_date DATE NOT NULL,
    phone VARCHAR(20) NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_card_number (card_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 予約テーブル
CREATE TABLE IF NOT EXISTS bookings (
    booking_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    time_slot VARCHAR(10) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT '予約済',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE,
    INDEX idx_booking_date (booking_date),
    INDEX idx_patient_id (patient_id),
    INDEX idx_date_time (booking_date, time_slot)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 営業日テーブル
CREATE TABLE IF NOT EXISTS business_days (
    business_date DATE PRIMARY KEY,
    is_open BOOLEAN NOT NULL DEFAULT TRUE,
    INDEX idx_is_open (is_open)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 管理者テーブル
CREATE TABLE IF NOT EXISTS admins (
    admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    admin_id_string VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    INDEX idx_admin_id_string (admin_id_string)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 初期データの投入
-- ============================================

-- 管理者アカウント（パスワード: admin123）
-- BCryptハッシュを使用（$記号を含む）
-- 既存のレコードを削除してから挿入
DELETE FROM admins WHERE admin_id_string = 'admin';
INSERT INTO admins (admin_id_string, password) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- サンプル営業日（今後30日間）
-- 既存のレコードを削除
DELETE FROM business_days WHERE business_date >= CURDATE() AND business_date <= DATE_ADD(CURDATE(), INTERVAL 30 DAY);

INSERT INTO business_days (business_date, is_open) VALUES
(CURDATE(), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 1 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 2 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 3 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 4 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 5 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 6 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 7 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 8 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 9 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 10 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 11 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 12 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 13 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 14 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 15 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 16 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 17 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 18 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 19 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 20 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 21 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 22 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 23 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 24 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 25 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 26 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 27 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 28 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 29 DAY), TRUE),
(DATE_ADD(CURDATE(), INTERVAL 30 DAY), TRUE);

-- ============================================
-- セットアップ完了メッセージ
-- ============================================
SELECT 'データベースセットアップが完了しました。' AS message;
SELECT '管理者アカウント: admin / パスワード: admin123' AS admin_info;

