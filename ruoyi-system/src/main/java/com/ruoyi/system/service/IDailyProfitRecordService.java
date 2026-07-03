package com.ruoyi.system.service;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.system.domain.DailyProfitRecord;

public interface IDailyProfitRecordService
{
    public DailyProfitRecord selectDailyProfitRecordById(Long id);

    public DailyProfitRecord selectDailyProfitRecordByDate(java.util.Date recordDate);

    public List<DailyProfitRecord> selectDailyProfitRecordList(DailyProfitRecord record);

    public int insertDailyProfitRecord(DailyProfitRecord record);

    public int updateDailyProfitRecord(DailyProfitRecord record);

    public int deleteDailyProfitRecordByIds(String ids);

    public BigDecimal selectWeeklyProfit();

    public BigDecimal selectMonthlyProfit();

    public BigDecimal selectYearlyProfit();
}