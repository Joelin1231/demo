package com.cathay.financial.beck.demo.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cathay.financial.beck.demo.dto.CoindeskApi;
import com.cathay.financial.beck.demo.dto.CurrencyRate;
import com.cathay.financial.beck.demo.dto.TransformedData;
import com.cathay.financial.beck.demo.entity.Currency;
import com.cathay.financial.beck.demo.repository.CurrencyRepository;

@Service
public class CoindeskService {
    // 外部 API 路徑
    private static final String COINDESK_API_URL = "https://kengp3.github.io/blog/coindesk.json";
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private CurrencyRepository currencyRepository; // 用來查詢中文幣別名稱

    /**
     * 呼叫 Coindesk API 並進行資料轉換
     */
    public TransformedData fetchAndTransformData() {
        // 1. 呼叫外部 API
        CoindeskApi coindeskApi = restTemplate.getForObject(COINDESK_API_URL, CoindeskApi.class);
        
        if (coindeskApi == null || coindeskApi.getBpi() == null) {
            throw new RuntimeException("無法取得或解析 Coindesk API 資料");
        }

        // 2. 轉換更新時間 (要求格式: 1990/01/01 00:00:00)
        String originalTimeIso = coindeskApi.getTime().getUpdatedISO();
        DateTimeFormatter parser = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.ENGLISH);
        LocalDateTime dateTime = LocalDateTime.parse(originalTimeIso, parser);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        String formattedTime = dateTime.format(formatter);
        
        // 3. 轉換幣別資訊
        List<TransformedData.CurrencyDetail> details = new ArrayList<>();
        
        for (CurrencyRate rate : coindeskApi.getBpi().values()) {
            // 從本地資料庫查詢中文名稱
            String code = rate.getCode();
            Currency currency = currencyRepository.findById(code).orElse(null);
            
            String chineseName = (currency != null) ? currency.getChineseName() : "未知幣別";

            TransformedData.CurrencyDetail detail = new TransformedData.CurrencyDetail(
                code,
                chineseName,
                BigDecimal.valueOf(rate.getRate_float()) // 使用 rate_float 欄位作為匯率
            );
            details.add(detail);
        }
        
        // 4. 組織最終的傳輸物件
        return new TransformedData(formattedTime, details);
    }
}
