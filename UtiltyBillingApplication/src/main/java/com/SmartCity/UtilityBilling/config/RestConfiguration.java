package com.SmartCity.UtilityBilling.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestConfiguration {
    @Bean
    public RestClient getRestClient(){
        return RestClient.create();
    }
}
