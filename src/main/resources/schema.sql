-- 建立幣別與中文名稱對應的資料表
CREATE TABLE IF NOT EXISTS currency (
    code VARCHAR(3) PRIMARY KEY,       -- 幣別代碼 (e.g., USD, GBP)
    chinese_name VARCHAR(50) NOT NULL  -- 幣別中文名稱
);