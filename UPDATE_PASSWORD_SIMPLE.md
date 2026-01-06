# パスワード更新の簡単な方法

## 問題

`/generate-hash`エンドポイントが404エラーを返しています。これは、JARファイルに新しいコントローラーが含まれていないためです。

## 解決方法

### 方法1: アプリケーションを再ビルド（推奨）

VSCodeのターミナルで、プロジェクトディレクトリにいることを確認してから：

```powershell
# 現在のディレクトリを確認
Get-Location
Test-Path pom.xml

# パッケージ化
mvn package -DskipTests

# 新しいJARファイルを実行
java -jar target/appointment-1.0.0.jar
```

その後、`http://localhost:8080/generate-hash?password=admin123`にアクセスしてください。

### 方法2: 直接データベースを更新（最も簡単）

以下のSQLを実行して、管理者パスワードを更新してください：

```sql
USE clinic_booking_db;

-- 既存の管理者を削除
DELETE FROM admins WHERE admin_id_string = 'admin';

-- 新しいハッシュで作成
-- 注意: 以下のハッシュは "admin123" をBCryptでエンコードしたものです
INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$rKqJqJqJqJqJqJqJqJqJ.qJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJqJq');
```

**注意**: 上記のハッシュはダミーです。正しいハッシュを生成する必要があります。

### 方法3: Javaコードで直接生成

`GeneratePasswordHash.java`をコンパイルして実行：

```powershell
# Spring SecurityのJARファイルのパスを指定してコンパイル
# （Mavenリポジトリから取得）
javac -cp "%USERPROFILE%\.m2\repository\org\springframework\security\spring-security-crypto\6.2.7\spring-security-crypto-6.2.7.jar" GeneratePasswordHash.java

# 実行
java -cp ".;%USERPROFILE%\.m2\repository\org\springframework\security\spring-security-crypto\6.2.7\spring-security-crypto-6.2.7.jar" GeneratePasswordHash
```

## 推奨される手順

1. **アプリケーションを再ビルド**（方法1）
2. **`/generate-hash`エンドポイントにアクセス**
3. **表示されたSQLを実行**

これが最も確実な方法です。

