package com.cathay.financial.beck.demo.dto;

import java.util.Map;

public class CoindeskApi {
    
    private TimeInfo time;
    private String disclaimer;
    private String chartName;
    // 使用 Map<String, CurrencyRate> 來映射動態的幣別代碼
    private Map<String, CurrencyRate> bpi;

    public CoindeskApi() {}

    public TimeInfo getTime() { return time; }
    public void setTime(TimeInfo time) { this.time = time; }

    public String getDisclaimer() { return disclaimer; }
    public void setDisclaimer(String disclaimer) { this.disclaimer = disclaimer; }

    public String getChartName() { return chartName; }
    public void setChartName(String chartName) { this.chartName = chartName; }

    public Map<String, CurrencyRate> getBpi() { return bpi; }
    public void setBpi(Map<String, CurrencyRate> bpi) { this.bpi = bpi; }

    
}
