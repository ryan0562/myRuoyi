CREATE TABLE IF NOT EXISTS `stock_account_config` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `account_name` VARCHAR(100) NOT NULL COMMENT '账户名称',
  `broker_name` VARCHAR(100) DEFAULT NULL COMMENT '券商名称',
  `account_number` VARCHAR(50) DEFAULT NULL COMMENT '账户号',
  `total_assets` DECIMAL(15,2) DEFAULT '0.00' COMMENT '总资产',
  `available_funds` DECIMAL(15,2) DEFAULT '0.00' COMMENT '可用资金',
  `market_value` DECIMAL(15,2) DEFAULT '0.00' COMMENT '持仓市值',
  `total_profit` DECIMAL(12,2) DEFAULT '0.00' COMMENT '累计盈亏',
  `init_capital` DECIMAL(15,2) DEFAULT '0.00' COMMENT '初始资金',
  `api_key` VARCHAR(200) DEFAULT NULL COMMENT 'API密钥（加密存储）',
  `api_secret` VARCHAR(200) DEFAULT NULL COMMENT 'API密钥（加密存储）',
  `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
  `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
  `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='股票账户配置表';

INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `url`, `menu_type`, `visible`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) 
VALUES ('账户配置', (SELECT menu_id FROM sys_menu WHERE menu_name = '股票管理'), '2', '/system/stock/account', 'C', '0', 'system:stock:account', '', 'admin', NOW(), 'admin', NOW(), '股票账户配置');