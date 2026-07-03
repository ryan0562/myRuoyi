ALTER TABLE daily_profit_record ADD COLUMN review VARCHAR(1000) DEFAULT NULL COMMENT '复盘' AFTER total_assets;
ALTER TABLE daily_profit_record ADD COLUMN insights VARCHAR(1000) DEFAULT NULL COMMENT '心得' AFTER review;
ALTER TABLE daily_profit_record DROP COLUMN remark;