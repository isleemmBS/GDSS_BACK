package com.GDSS.react_agent.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@EnableConfigurationProperties(AppConfigProperties.class)
public class AppConfig {

    @Autowired
    private AppConfigProperties appConfigProperties;

    @Bean
    public WebClient gdssWebClient() {
        return WebClient.builder()
                .baseUrl(appConfigProperties.getGdssBackendUrl())
                .build();
    }

    @Bean
    public WebClient llmWebClient() {
        return WebClient.builder()
                .baseUrl(appConfigProperties.getLlm().getBaseUrl())
                .defaultHeader("Authorization", "Bearer " + appConfigProperties.getLlm().getApiKey())
                .build();
    }
}