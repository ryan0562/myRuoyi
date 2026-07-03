package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.StockAccountConfig;
import com.ruoyi.system.mapper.StockAccountConfigMapper;
import com.ruoyi.system.service.IStockAccountConfigService;

@Service
public class StockAccountConfigServiceImpl implements IStockAccountConfigService
{
    @Autowired
    private StockAccountConfigMapper stockAccountConfigMapper;

    @Override
    public StockAccountConfig selectStockAccountConfigById(Long id)
    {
        return stockAccountConfigMapper.selectStockAccountConfigById(id);
    }

    @Override
    public List<StockAccountConfig> selectStockAccountConfigList(StockAccountConfig config)
    {
        return stockAccountConfigMapper.selectStockAccountConfigList(config);
    }

    @Override
    public int insertStockAccountConfig(StockAccountConfig config)
    {
        return stockAccountConfigMapper.insertStockAccountConfig(config);
    }

    @Override
    public int updateStockAccountConfig(StockAccountConfig config)
    {
        return stockAccountConfigMapper.updateStockAccountConfig(config);
    }

    @Override
    public int deleteStockAccountConfigByIds(String ids)
    {
        return stockAccountConfigMapper.deleteStockAccountConfigByIds(Convert.toStrArray(ids));
    }
}