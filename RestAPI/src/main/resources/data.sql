-- 初期データの挿入
INSERT INTO recipes (title, making_time, serves, ingredients, cost, created_at, updated_at) 
VALUES 
('チキンカレー', '45分', '4人', '玉ねぎ,肉,スパイス', 1000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('オムライス', '30分', '2人', '玉ねぎ,卵,スパイス,醤油', 700, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('ハンバーグ', '25分', '2人', 'ひき肉,玉ねぎ,パン粉,卵', 800, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('パスタ', '15分', '1人', 'パスタ,トマト,にんにく,オリーブオイル', 400, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
