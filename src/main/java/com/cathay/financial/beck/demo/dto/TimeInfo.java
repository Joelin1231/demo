package com.cathay.financial.beck.demo.dto;

public class TimeInfo {
    // 時間相關資訊
    private String updated;
    // ISO 8601 格式的時間
    private String updatedISO;
    // 英國時間格式的時間
    private String updateduk;
    
    public TimeInfo() {}

    public String getUpdated() { return updated; }
    public void setUpdated(String updated) { this.updated = updated; }
    
    public String getUpdatedISO() { return updatedISO; }
    public void setUpdatedISO(String updatedISO) { this.updatedISO = updatedISO; }

    public String getUpdateduk() { return updateduk; }
    public void setUpdateduk(String updateduk) { this.updateduk = updateduk; }
    
}
