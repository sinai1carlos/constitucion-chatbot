package com.constitucion.chat_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${rasa.server.url:http://localhost:5005}")
    private String rasaUrl;

    @Value("${knowledge.service.url:http://localhost:8082}")
    private String knowledgeServiceUrl;

    // WebClient para RASA
    @Bean
    public WebClient rasaWebClient() {
        return WebClient.builder()
                .baseUrl(rasaUrl)
                .build();
    }

    // WebClient para Knowledge Service
    @Bean
    public WebClient knowledgeWebClient() {
        return WebClient.builder()
                .baseUrl(knowledgeServiceUrl)
                .build();
    }
}