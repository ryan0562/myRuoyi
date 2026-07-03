package com.ruoyi.web.controller.system;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.DailyProfitRecord;
import com.ruoyi.system.service.IDailyProfitRecordService;

@Controller
@RequestMapping("/system/stock")
public class DailyProfitRecordController extends BaseController
{
    private String prefix = "system/stock";

    @Autowired
    private IDailyProfitRecordService dailyProfitRecordService;

    @GetMapping()
    public String stock()
    {
        return prefix + "/stock";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(DailyProfitRecord record)
    {
        startPage();
        List<DailyProfitRecord> list = dailyProfitRecordService.selectDailyProfitRecordList(record);
        return getDataTable(list);
    }

    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    @Log(title = "每日盈亏", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(DailyProfitRecord record)
    {
        record.setCreateBy(getLoginName());
        return toAjax(dailyProfitRecordService.insertDailyProfitRecord(record));
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("record", dailyProfitRecordService.selectDailyProfitRecordById(id));
        return prefix + "/edit";
    }

    @Log(title = "每日盈亏", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(DailyProfitRecord record)
    {
        record.setUpdateBy(getLoginName());
        return toAjax(dailyProfitRecordService.updateDailyProfitRecord(record));
    }

    @Log(title = "每日盈亏", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(dailyProfitRecordService.deleteDailyProfitRecordByIds(ids));
    }

    @GetMapping("/statistics")
    @ResponseBody
    public AjaxResult statistics()
    {
        Map<String, Object> result = new HashMap<>();
        BigDecimal weekly = dailyProfitRecordService.selectWeeklyProfit();
        BigDecimal monthly = dailyProfitRecordService.selectMonthlyProfit();
        BigDecimal yearly = dailyProfitRecordService.selectYearlyProfit();
        result.put("weeklyProfit", weekly != null ? weekly.doubleValue() : 0.0);
        result.put("monthlyProfit", monthly != null ? monthly.doubleValue() : 0.0);
        result.put("yearlyProfit", yearly != null ? yearly.doubleValue() : 0.0);
        return AjaxResult.success(result);
    }
}