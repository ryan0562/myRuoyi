USE ry;

DROP TABLE IF EXISTS `daily_profit_record`;

CREATE TABLE `daily_profit_record` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `record_date` DATE NOT NULL COMMENT '记录日期',
  `profit_loss` DECIMAL(12,2) DEFAULT '0.00' COMMENT '盈亏金额',
  `profit_rate` DECIMAL(6,2) DEFAULT '0.00' COMMENT '收益率(%)',
  `total_assets` DECIMAL(15,2) DEFAULT '0.00' COMMENT '总资产',
  `review` VARCHAR(1000) DEFAULT NULL COMMENT '复盘',
  `insights` VARCHAR(1000) DEFAULT NULL COMMENT '心得',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_record_date` (`record_date`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='账户每日盈亏记录表';

DELETE FROM sys_menu WHERE menu_name = '股票管理';
DELETE FROM sys_menu WHERE menu_name = '交易记录';
DELETE FROM sys_menu WHERE menu_name = '每日盈亏';

INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `url`, `menu_type`, `visible`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('股票管理', '0', '6', 'stock', 'M', '0', '', 'fa fa-line-chart', 'admin', NOW(), 'admin', NOW(), '股票账户盈亏管理');

SET @parent_id = (SELECT menu_id FROM sys_menu WHERE menu_name = '股票管理');

INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `url`, `menu_type`, `visible`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('每日盈亏', @parent_id, '1', '/system/stock', 'C', '0', 'system:stock:list', '', 'admin', NOW(), 'admin', NOW(), '账户每日盈亏记录');

INSERT INTO `daily_profit_record` (`record_date`, `profit_loss`, `profit_rate`, `total_assets`, `review`, `insights`, `create_by`, `create_time`) VALUES
(CURDATE() - INTERVAL 6 DAY, 500.00, 0.50, 100500.00, '今日买入XX股票', '市场行情不错', 'admin', NOW()),
(CURDATE() - INTERVAL 5 DAY, -200.00, -0.20, 100300.00, '今日卖出XX股票', '操作有点着急', 'admin', NOW()),
(CURDATE() - INTERVAL 4 DAY, 800.00, 0.80, 101100.00, '今日加仓', '看好后市', 'admin', NOW()),
(CURDATE() - INTERVAL 3 DAY, 300.00, 0.30, 101400.00, '今日持仓观望', '等待机会', 'admin', NOW()),
(CURDATE() - INTERVAL 2 DAY, -100.00, -0.10, 101300.00, '小幅回调', '正常波动', 'admin', NOW()),
(CURDATE() - INTERVAL 1 DAY, 600.00, 0.59, 101900.00, '今日大涨', '把握了好时机', 'admin', NOW()),
(CURDATE(), 400.00, 0.39, 102300.00, '今日继续盈利', '保持良好心态', 'admin', NOW());