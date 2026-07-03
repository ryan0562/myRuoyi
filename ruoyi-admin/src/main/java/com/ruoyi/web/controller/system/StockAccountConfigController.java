package com.ruoyi.web.controller.system;

import java.util.List;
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
import com.ruoyi.system.domain.StockAccountConfig;
import com.ruoyi.system.service.IStockAccountConfigService;

@Controller
@RequestMapping("/system/stock/account")
public class StockAccountConfigController extends BaseController
{
    private String prefix = "system/stock";

    @Autowired
    private IStockAccountConfigService stockAccountConfigService;

    @GetMapping()
    public String account()
    {
        return prefix + "/account";
    }

    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(StockAccountConfig config)
    {
        startPage();
        List<StockAccountConfig> list = stockAccountConfigService.selectStockAccountConfigList(config);
        return getDataTable(list);
    }

    @GetMapping("/add")
    public String add()
    {
        return prefix + "/account_add";
    }

    @Log(title = "账户配置", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(StockAccountConfig config)
    {
        config.setCreateBy(getLoginName());
        return toAjax(stockAccountConfigService.insertStockAccountConfig(config));
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, ModelMap mmap)
    {
        mmap.put("config", stockAccountConfigService.selectStockAccountConfigById(id));
        return prefix + "/account_edit";
    }

    @Log(title = "账户配置", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(StockAccountConfig config)
    {
        config.setUpdateBy(getLoginName());
        return toAjax(stockAccountConfigService.updateStockAccountConfig(config));
    }

    @Log(title = "账户配置", businessType = BusinessType.DELETE)
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(stockAccountConfigService.deleteStockAccountConfigByIds(ids));
    }
}