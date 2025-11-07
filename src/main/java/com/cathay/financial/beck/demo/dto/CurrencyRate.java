package com.cathay.financial.beck.demo.dto;

public class CurrencyRate {
    // 幣別相關資訊
    private String code;
    // 幣別符號
    private String symbol;
    // 匯率
    private String rate;
    // 描述
    private String description;
    // 匯率
    private double rate_float;

    public CurrencyRate() {}

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getRate() { return rate; }
    public void setRate(String rate) { this.rate = rate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRate_float() { return rate_float; }
    public void setRate_float(double rate_float) { this.rate_float = rate_float; }
}
