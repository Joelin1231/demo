package com.cathay.financial.beck.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
    
    // 建立一個 RestTemplate Bean 供全域使用
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}