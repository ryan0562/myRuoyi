package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

public class StockAccountConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String accountName;

    private String brokerName;

    private String accountNumber;

    private BigDecimal totalAssets;

    private BigDecimal availableFunds;

    private BigDecimal marketValue;

    private BigDecimal totalProfit;

    private BigDecimal initCapital;

    private String apiKey;

    private String apiSecret;

    private String status;

    private String remark;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getAccountName()
    {
        return accountName;
    }

    public void setAccountName(String accountName)
    {
        this.accountName = accountName;
    }

    public String getBrokerName()
    {
        return brokerName;
    }

    public void setBrokerName(String brokerName)
    {
        this.brokerName = brokerName;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber)
    {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getTotalAssets()
    {
        return totalAssets;
    }

    public void setTotalAssets(BigDecimal totalAssets)
    {
        this.totalAssets = totalAssets;
    }

    public BigDecimal getAvailableFunds()
    {
        return availableFunds;
    }

    public void setAvailableFunds(BigDecimal availableFunds)
    {
        this.availableFunds = availableFunds;
    }

    public BigDecimal getMarketValue()
    {
        return marketValue;
    }

    public void setMarketValue(BigDecimal marketValue)
    {
        this.marketValue = marketValue;
    }

    public BigDecimal getTotalProfit()
    {
        return totalProfit;
    }

    public void setTotalProfit(BigDecimal totalProfit)
    {
        this.totalProfit = totalProfit;
    }

    public BigDecimal getInitCapital()
    {
        return initCapital;
    }

    public void setInitCapital(BigDecimal initCapital)
    {
        this.initCapital = initCapital;
    }

    public String getApiKey()
    {
        return apiKey;
    }

    public void setApiKey(String apiKey)
    {
        this.apiKey = apiKey;
    }

    public String getApiSecret()
    {
        return apiSecret;
    }

    public void setApiSecret(String apiSecret)
    {
        this.apiSecret = apiSecret;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("accountName", getAccountName())
            .append("brokerName", getBrokerName())
            .append("accountNumber", getAccountNumber())
            .append("totalAssets", getTotalAssets())
            .append("availableFunds", getAvailableFunds())
            .append("marketValue", getMarketValue())
            .append("totalProfit", getTotalProfit())
            .append("initCapital", getInitCapital())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}