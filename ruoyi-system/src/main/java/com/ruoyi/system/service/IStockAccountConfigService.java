package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StockAccountConfig;

public interface IStockAccountConfigService
{
    public StockAccountConfig selectStockAccountConfigById(Long id);

    public List<StockAccountConfig> selectStockAccountConfigList(StockAccountConfig config);

    public int insertStockAccountConfig(StockAccountConfig config);

    public int updateStockAccountConfig(StockAccountConfig config);

    public int deleteStockAccountConfigByIds(String ids);
}