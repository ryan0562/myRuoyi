package com.ruoyi.system.service.impl;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.DailyProfitRecord;
import com.ruoyi.system.mapper.DailyProfitRecordMapper;
import com.ruoyi.system.service.IDailyProfitRecordService;

@Service
public class DailyProfitRecordServiceImpl implements IDailyProfitRecordService
{
    @Autowired
    private DailyProfitRecordMapper dailyProfitRecordMapper;

    @Override
    public DailyProfitRecord selectDailyProfitRecordById(Long id)
    {
        return dailyProfitRecordMapper.selectDailyProfitRecordById(id);
    }

    @Override
    public DailyProfitRecord selectDailyProfitRecordByDate(java.util.Date recordDate)
    {
        return dailyProfitRecordMapper.selectDailyProfitRecordByDate(recordDate);
    }

    @Override
    public List<DailyProfitRecord> selectDailyProfitRecordList(DailyProfitRecord record)
    {
        return dailyProfitRecordMapper.selectDailyProfitRecordList(record);
    }

    @Override
    public int insertDailyProfitRecord(DailyProfitRecord record)
    {
        return dailyProfitRecordMapper.insertDailyProfitRecord(record);
    }

    @Override
    public int updateDailyProfitRecord(DailyProfitRecord record)
    {
        return dailyProfitRecordMapper.updateDailyProfitRecord(record);
    }

    @Override
    public int deleteDailyProfitRecordByIds(String ids)
    {
        return dailyProfitRecordMapper.deleteDailyProfitRecordByIds(Convert.toStrArray(ids));
    }

    @Override
    public BigDecimal selectWeeklyProfit()
    {
        return dailyProfitRecordMapper.selectWeeklyProfit();
    }

    @Override
    public BigDecimal selectMonthlyProfit()
    {
        return dailyProfitRecordMapper.selectMonthlyProfit();
    }

    @Override
    public BigDecimal selectYearlyProfit()
    {
        return dailyProfitRecordMapper.selectYearlyProfit();
    }
}