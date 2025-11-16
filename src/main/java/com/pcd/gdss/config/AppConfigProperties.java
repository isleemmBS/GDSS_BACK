package com.GDSS.react_agent.config;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

@Configuration
@ConfigurationProperties(prefix = "app")
@Validated
public class AppConfigProperties {

    @NotEmpty(message = "GDSS backend URL must not be empty")
    private String gdssBackendUrl;

    @NotNull(message = "LLM configuration must not be null")
    @NestedConfigurationProperty
    private LlmConfig llm;

    public String getGdssBackendUrl() {
        return gdssBackendUrl;
    }

    public void setGdssBackendUrl(String gdssBackendUrl) {
        this.gdssBackendUrl = gdssBackendUrl;
    }

    public LlmConfig getLlm() {
        return llm;
    }

    public void setLlm(LlmConfig llm) {
        this.llm = llm;
    }

    // ✅ Properly nested and validated inner class
    @Validated
    public static class LlmConfig {

        @NotEmpty(message = "LLM API key must not be empty")
        private String apiKey;

        @NotEmpty(message = "LLM base URL must not be empty")
        private String baseUrl;

        public String getApiKey() {
            return apiKey;
        }

        public void setApiKey(String apiKey) {
            this.apiKey = apiKey;
        }

        public String getBaseUrl() {
            return baseUrl;
        }

        public void setBaseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
        }
    }
}
