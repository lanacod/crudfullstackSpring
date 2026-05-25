package com.exemplo.matriculaservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Expoe o RestTemplate como bean gerenciado pelo Spring.
 * Usado pelo MatriculaService para chamar outros microservicos via HTTP.
 */
@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
