CREATE TABLE `stock_trade_record` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `trade_date` DATE NOT NULL COMMENT '交易日期',
  `stock_code` VARCHAR(20) NOT NULL COMMENT '股票代码',
  `stock_name` VARCHAR(100) NOT NULL COMMENT '股票名称',
  `operation_type` CHAR(1) NOT NULL COMMENT '操作类型（1买入 2卖出）',
  `price` DECIMAL(10,2) NOT NULL COMMENT '交易价格',
  `quantity` INT(11) NOT NULL COMMENT '交易数量',
  `amount` DECIMAL(12,2) NOT NULL COMMENT '交易金额',
  `profit_loss` DECIMAL(12,2) DEFAULT '0.00' COMMENT '盈亏金额',
  `profit_rate` DECIMAL(6,2) DEFAULT '0.00' COMMENT '收益率(%)',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_trade_date` (`trade_date`),
  KEY `idx_stock_code` (`stock_code`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='股票交易记录表';

INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `url`, `menu_type`, `visible`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('股票管理', '2', '6', 'stock', 'M', '0', '', 'fa fa-line-chart', 'admin', NOW(), 'admin', NOW(), '股票交易记录管理');

INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `url`, `menu_type`, `visible`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('交易记录', (SELECT menu_id FROM sys_menu WHERE menu_name = '股票管理'), '1', '/system/stock', 'C', '0', 'system:stock:list', '', 'admin', NOW(), 'admin', NOW(), '股票交易记录列表');