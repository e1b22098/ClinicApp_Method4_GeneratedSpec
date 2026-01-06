package com.unknownclinic.appointment.controller;

import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * パスワードハッシュ生成用コントローラー（開発用）
 * 本番環境では削除してください
 */
@RestController
public class PasswordHashController {

    @GetMapping(value = "/generate-hash", produces = MediaType.TEXT_PLAIN_VALUE)
    public String generateHash(@RequestParam(required = false, defaultValue = "admin123") String password) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashedPassword = encoder.encode(password);
        
        String sql = "UPDATE admins SET password = '" + hashedPassword + "' WHERE admin_id_string = 'admin';";
        
        return "パスワード: " + password + "\n" +
               "ハッシュ: " + hashedPassword + "\n\n" +
               "SQL更新文:\n" + sql;
    }
}

