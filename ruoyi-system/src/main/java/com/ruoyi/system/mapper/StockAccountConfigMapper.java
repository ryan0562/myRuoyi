package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.StockAccountConfig;

public interface StockAccountConfigMapper
{
    public StockAccountConfig selectStockAccountConfigById(Long id);

    public List<StockAccountConfig> selectStockAccountConfigList(StockAccountConfig config);

    public int insertStockAccountConfig(StockAccountConfig config);

    public int updateStockAccountConfig(StockAccountConfig config);

    public int deleteStockAccountConfigByIds(String[] ids);
}