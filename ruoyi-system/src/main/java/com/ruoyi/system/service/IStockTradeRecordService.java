package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StockTradeRecord;

public interface IStockTradeRecordService
{
    public StockTradeRecord selectStockTradeRecordById(Long id);

    public List<StockTradeRecord> selectStockTradeRecordList(StockTradeRecord record);

    public int insertStockTradeRecord(StockTradeRecord record);

    public int updateStockTradeRecord(StockTradeRecord record);

    public int deleteStockTradeRecordByIds(String ids);
}