package com.cathay.financial.beck.demo.controller;

// 必要的 Spring Boot 測試套件
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
// 必要的 JUnit 5 測試套件
import org.junit.jupiter.api.Test;
// 處理 Web 請求
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.http.MediaType;

// 確保測試後資料庫回復到初始狀態（非常重要）
import org.springframework.transaction.annotation.Transactional;

import com.cathay.financial.beck.demo.entity.Currency;
import com.cathay.financial.beck.demo.repository.CurrencyRepository;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;


/**
 * 測試幣別資料表 (Currency) 的 CRUD API
 * 1. @SpringBootTest: 載入完整的 Spring 應用程式上下文。
 * 2. @AutoConfigureMockMvc: 配置並注入 MockMvc 實例，用於發送虛擬 HTTP 請求。
 * 3. @Transactional: 確保每個測試方法對資料庫的修改在測試結束後自動回滾 (Rollback)，使資料庫保持乾淨狀態，避免測試間相互影響。
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional 
public class CurrencyControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CurrencyRepository currencyRepository;

    private static final String API_PATH = "/api/currencies"; 

    private static final Currency TEST_EUR = new Currency("EUR", "歐元");
    private static final Currency TEST_GBP = new Currency("GBP", "英鎊");

    /**
     * 測試：新增幣別 (POST)
     */
    @Test
    void test_CreateCurrency_Success() throws Exception {
        // 1. 準備請求的 JSON Payload
        String requestJson = "{\"code\": \"JPY\", \"chineseName\": \"日圓\"}";

        // 2. 執行 POST 請求並驗證結果
        mockMvc.perform(MockMvcRequestBuilders.post(API_PATH)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                
                // 3. 期望結果驗證
                .andExpect(status().isCreated()) // 檢查 HTTP 狀態碼是否為 201 Created
                .andExpect(jsonPath("$.code").value("JPY")) // 檢查回傳 JSON 中的幣別代碼
                .andExpect(jsonPath("$.chineseName").value("日圓")) // 檢查回傳 JSON 中的中文名稱
                
                // 4. (可選) 印出詳細的請求與回應內容，方便除錯
                .andDo(print()); 
    }

    /**
     * 測試：查詢所有幣別 (GET All)
     */
    @Test
    void test_ReadAllCurrencies_Success() throws Exception {
        // 註：因為使用了 @Transactional，如果前面沒有創建資料，這裡會是空列表。
        //     在實際測試中，通常會在這裡使用 @Sql 或 @BeforeEach 預先插入測試資料。
        
        // 假設資料庫已有一筆初始化資料 (e.g., USD: 美元)

        // 1. 執行 GET 請求
        mockMvc.perform(MockMvcRequestBuilders.get(API_PATH)
                .contentType(MediaType.APPLICATION_JSON))
                
                // 2. 期望結果驗證
                .andExpect(status().isOk()) // 檢查 HTTP 狀態碼是否為 200 OK
                .andExpect(jsonPath("$").isArray()) // 檢查回傳的 JSON 是否為陣列
                .andExpect(jsonPath("$[0].code").exists()) // 檢查陣列中第一個元素是否有 'code' 欄位
                
                // 3. (可選) 印出詳細的請求與回應內容
                .andDo(print()); 
    }
    
    /**
     * 測試：更新幣別 - 成功 (PUT /api/currencies/{code})
     * 步驟：1. 預先插入一筆資料。 2. 執行 PUT 請求。 3. 驗證回應。
     */
    @Test
    void test_UpdateCurrency_Success() throws Exception {
        // 1. 準備資料：使用 Repository 確保要更新的資料存在
        currencyRepository.save(TEST_EUR); // 插入初始資料 (EUR: 歐元)
        
        // 準備更新請求的 JSON：將「歐元」更新為「歐羅」
        String updatedChineseName = "歐羅";
        String requestJson = String.format("{\"code\": \"%s\", \"chineseName\": \"%s\"}", TEST_EUR.getCode(), updatedChineseName);
        
        // 2. 執行 PUT 請求
        mockMvc.perform(MockMvcRequestBuilders.put(API_PATH + "/{code}", TEST_EUR.getCode())
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                
                // 3. 驗證回應：狀態碼 200 OK
                .andExpect(status().isOk())
                // 驗證回應中的中文名稱是否已被更新
                .andExpect(jsonPath("$.code").value(TEST_EUR.getCode()))
                .andExpect(jsonPath("$.chineseName").value(updatedChineseName))
                .andDo(print());
    }

    /**
     * 測試：更新幣別 - 找不到目標幣別 (PUT /api/currencies/{code})
     * 步驟：對一個不存在的 Code 執行 PUT 請求。
     */
    @Test
    void test_UpdateCurrency_NotFound() throws Exception {
        final String nonExistentCode = "TWD";
        
        // 準備請求的 JSON (內容不重要，但格式要對)
        String requestJson = "{\"code\": \"TWD\", \"chineseName\": \"新台幣\"}";
        
        // 執行 PUT 請求到一個不存在的資源
        mockMvc.perform(MockMvcRequestBuilders.put(API_PATH + "/{code}", nonExistentCode)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                
                // 驗證回應：狀態碼 404 Not Found
                .andExpect(status().isNotFound())
                .andDo(print());
    }

    // ------------------------------------
    // 新增的刪除 (DELETE) 測試
    // ------------------------------------

    /**
     * 測試：刪除幣別 - 成功 (DELETE /api/currencies/{code})
     * 步驟：1. 預先插入一筆資料。 2. 執行 DELETE 請求。 3. 驗證回應狀態碼。
     */
    @Test
    void test_DeleteCurrency_Success() throws Exception {
        // 1. 準備資料：使用 Repository 確保要刪除的資料存在
        currencyRepository.save(TEST_GBP); // 插入初始資料 (GBP: 英鎊)
        
        // 2. 執行 DELETE 請求
        mockMvc.perform(MockMvcRequestBuilders.delete(API_PATH + "/{code}", TEST_GBP.getCode()))
                
                // 3. 驗證回應：狀態碼 204 No Content
                .andExpect(status().isNoContent())
                .andDo(print());
        
        // 額外驗證 (可選)：驗證資料庫中是否真的不存在了
        mockMvc.perform(MockMvcRequestBuilders.get(API_PATH + "/{code}", TEST_GBP.getCode()))
                .andExpect(status().isNotFound()); // 再次查詢應該會得到 404
    }

    /**
     * 測試：刪除幣別 - 找不到目標幣別 (DELETE /api/currencies/{code})
     * 步驟：對一個不存在的 Code 執行 DELETE 請求。
     */
    @Test
    void test_DeleteCurrency_NotFound() throws Exception {
        final String nonExistentCode = "TWD";
        
        // 執行 DELETE 請求到一個不存在的資源
        mockMvc.perform(MockMvcRequestBuilders.delete(API_PATH + "/{code}", nonExistentCode))
                
                // 驗證回應：狀態碼 404 Not Found
                .andExpect(status().isNotFound())
                .andDo(print());
    }
}