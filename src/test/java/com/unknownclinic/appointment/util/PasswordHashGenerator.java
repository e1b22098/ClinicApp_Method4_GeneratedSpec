package com.unknownclinic.appointment.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * パスワードハッシュ生成用ユーティリティ
 * 管理者パスワードの正しいハッシュを生成するために使用
 */
public class PasswordHashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "admin123";
        String hashedPassword = encoder.encode(password);
        System.out.println("パスワード: " + password);
        System.out.println("ハッシュ: " + hashedPassword);
        System.out.println();
        System.out.println("SQL更新文:");
        System.out.println("UPDATE admins SET password = '" + hashedPassword + "' WHERE admin_id_string = 'admin';");
    }
}

