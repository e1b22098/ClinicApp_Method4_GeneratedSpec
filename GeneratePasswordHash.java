import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * パスワードハッシュ生成用スタンドアロンJavaプログラム
 * コンパイル: javac -cp "path/to/spring-security-crypto.jar" GeneratePasswordHash.java
 * 実行: java -cp ".:path/to/spring-security-crypto.jar" GeneratePasswordHash
 */
public class GeneratePasswordHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "admin123";
        String hashedPassword = encoder.encode(password);
        
        System.out.println("パスワード: " + password);
        System.out.println("ハッシュ: " + hashedPassword);
        System.out.println();
        System.out.println("SQL更新文:");
        System.out.println("USE clinic_booking_db;");
        System.out.println("DELETE FROM admins WHERE admin_id_string = 'admin';");
        System.out.println("INSERT INTO admins (admin_id_string, password) VALUES ('admin', '" + hashedPassword + "');");
    }
}

