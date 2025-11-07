package com.cathay.financial.beck.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cathay.financial.beck.demo.dto.TransformedData;
import com.cathay.financial.beck.demo.service.CoindeskService;

@RestController
@RequestMapping("/api/coindesk") // 定義新的 API 根路徑
public class CoindeskController {
    @Autowired
    private CoindeskService coindeskService;

    /**
     * 呼叫 Coindesk API 並進行資料轉換
     * 映射路徑: GET /api/coindesk/transformed
     */
    @GetMapping("/transformed")
    public ResponseEntity<TransformedData> getTransformedData() {
        try {
            TransformedData transformedData = coindeskService.fetchAndTransformData();
            return ResponseEntity.ok(transformedData);
        } catch (Exception e) {
            // 處理 API 呼叫失敗或解析錯誤
            // 實際專案中應記錄錯誤並返回更詳細的資訊，此處簡化處理
            System.err.println("Error fetching and transforming data: " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
