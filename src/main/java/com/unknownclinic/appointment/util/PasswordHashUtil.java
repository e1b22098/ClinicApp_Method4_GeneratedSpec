package com.unknownclinic.appointment.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * パスワードハッシュ生成ユーティリティ
 * 開発用：管理者パスワードのハッシュを生成
 */
public class PasswordHashUtil {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "admin123";
        String hashedPassword = encoder.encode(password);
        
        System.out.println("============================================");
        System.out.println("パスワードハッシュ生成");
        System.out.println("============================================");
        System.out.println("パスワード: " + password);
        System.out.println("ハッシュ: " + hashedPassword);
        System.out.println();
        System.out.println("SQL更新文:");
        System.out.println("USE clinic_booking_db;");
        System.out.println("DELETE FROM admins WHERE admin_id_string = 'admin';");
        System.out.println("INSERT INTO admins (admin_id_string, password) VALUES ('admin', '" + hashedPassword + "');");
        System.out.println("============================================");
    }
}

