package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.StockTradeRecord;
import com.ruoyi.system.mapper.StockTradeRecordMapper;
import com.ruoyi.system.service.IStockTradeRecordService;

@Service
public class StockTradeRecordServiceImpl implements IStockTradeRecordService
{
    @Autowired
    private StockTradeRecordMapper stockTradeRecordMapper;

    @Override
    public StockTradeRecord selectStockTradeRecordById(Long id)
    {
        return stockTradeRecordMapper.selectStockTradeRecordById(id);
    }

    @Override
    public List<StockTradeRecord> selectStockTradeRecordList(StockTradeRecord record)
    {
        return stockTradeRecordMapper.selectStockTradeRecordList(record);
    }

    @Override
    public int insertStockTradeRecord(StockTradeRecord record)
    {
        return stockTradeRecordMapper.insertStockTradeRecord(record);
    }

    @Override
    public int updateStockTradeRecord(StockTradeRecord record)
    {
        return stockTradeRecordMapper.updateStockTradeRecord(record);
    }

    @Override
    public int deleteStockTradeRecordByIds(String ids)
    {
        return stockTradeRecordMapper.deleteStockTradeRecordByIds(Convert.toStrArray(ids));
    }
}