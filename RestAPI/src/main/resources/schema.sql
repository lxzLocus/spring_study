-- テーブル定義（必要に応じて）
-- Spring BootのJPAが自動作成するので通常は不要
-- ただし、手動でテーブル構造を制御したい場合に使用

CREATE TABLE IF NOT EXISTS recipes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    making_time VARCHAR(100) NOT NULL,
    serves VARCHAR(100) NOT NULL,
    ingredients VARCHAR(300) NOT NULL,
    cost INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
