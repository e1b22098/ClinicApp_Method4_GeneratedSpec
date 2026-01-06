# MySQLコマンドラインの開き方

## 方法1: コマンドプロンプトまたはPowerShellから直接実行（推奨）

### ステップ1: コマンドプロンプトまたはPowerShellを開く
- `Win + R` キーを押す
- `cmd` または `powershell` と入力してEnter

### ステップ2: MySQLに接続
```bash
mysql -u root -p
```

パスワードを求められたら、MySQLのrootパスワードを入力します（通常は `1126` です）。

### ステップ3: データベースを選択
```sql
USE clinic_booking_db;
```

### ステップ4: SQLを実行
```sql
DELETE FROM admins WHERE admin_id_string = 'admin';

INSERT INTO admins (admin_id_string, password) 
VALUES ('admin', '$2a$10$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW');
```

### ステップ5: 確認
```sql
SELECT admin_id_string, LEFT(password, 30) AS password_preview FROM admins WHERE admin_id_string = 'admin';
```

### ステップ6: 終了
```sql
EXIT;
```

---

## 方法2: MySQL Workbenchを使用

1. **MySQL Workbenchを起動**
2. **ローカル接続をクリック**（通常は `root@localhost`）
3. **パスワードを入力**
4. **SQLタブでクエリを実行**

---

## 方法3: PowerShellから直接SQLファイルを実行

```powershell
# プロジェクトディレクトリに移動
cd "C:\Users\sunya\OneDrive - 大阪工業大学\ゼミ\診療予約管理システム\ClinicApp_Method4_GeneratedSpec"

# SQLファイルを実行
Get-Content database\fix-password-now.sql -Raw -Encoding UTF8 | mysql -u root -p
```

---

## 方法4: コマンドラインから直接SQLを実行

```powershell
mysql -u root -p -e "USE clinic_booking_db; DELETE FROM admins WHERE admin_id_string = 'admin'; INSERT INTO admins (admin_id_string, password) VALUES ('admin', '\$2a\$10\$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW');"
```

**注意**: PowerShellでは `$` が変数として解釈されるため、エスケープが必要です（`\$`）。

---

## 最も簡単な方法（推奨）

PowerShellで以下を実行：

```powershell
mysql -u root -p
```

パスワードを入力後、以下をコピー&ペースト：

```sql
USE clinic_booking_db;
DELETE FROM admins WHERE admin_id_string = 'admin';
INSERT INTO admins (admin_id_string, password) VALUES ('admin', '$2a$10$197clAHzxzVaIxL7CcEeYOAmB7mZwmU4D8IUQTUK9mv4dAbraUpeW');
SELECT admin_id_string, LEFT(password, 30) AS password_preview FROM admins WHERE admin_id_string = 'admin';
```

