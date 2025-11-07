package com.cathay.financial.beck.demo.dto;

import java.math.BigDecimal;
import java.util.List;

public class TransformedData {
    // A. 更新時間 (時間格式範例: 1990/01/01 00:00:00)
    private String updateTime;
    
    // B. 幣別相關資訊列表
    private List<CurrencyDetail> currencyDetails;

    public TransformedData(String updateTime, List<CurrencyDetail> currencyDetails) {
        this.updateTime = updateTime;
        this.currencyDetails = currencyDetails;
    }

    // --- Getter 和 Setter (存取方法) ---
    public String getUpdateTime() { return updateTime; }
    public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }
    public List<CurrencyDetail> getCurrencyDetails() { return currencyDetails; }
    public void setCurrencyDetails(List<CurrencyDetail> currencyDetails) { this.currencyDetails = currencyDetails; }
    
    /**
     * 內部類別: 幣別詳細資訊 (幣別, 幣別中文名稱, 以及匯率)
     */
    public static class CurrencyDetail {
        // 幣別代碼
        private String currencyCode;
        // 幣別中文名稱
        private String currencyChineseName;
        // 匯率
        private BigDecimal rate;

        public CurrencyDetail(String currencyCode, String currencyChineseName, BigDecimal rate) {
            this.currencyCode = currencyCode;
            this.currencyChineseName = currencyChineseName;
            this.rate = rate;
        }
        
        public String getCurrencyCode() { return currencyCode; }
        public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
        public String getCurrencyChineseName() { return currencyChineseName; }
        public void setCurrencyChineseName(String currencyChineseName) { this.currencyChineseName = currencyChineseName; }
        public BigDecimal getRate() { return rate; }
        public void setRate(BigDecimal rate) { this.rate = rate; }
    }
}
