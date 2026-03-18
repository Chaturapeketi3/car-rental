package com.carrental.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * Jackson configuration to ensure JavaTimeModule is registered.
 * This is required for SpringDoc/Swagger to correctly generate
 * OpenAPI schemas for Java 8+ date/time types (LocalDate, LocalDateTime, etc.)
 * Without this, /v3/api-docs may return a 500 error.
 */
@Configuration
public class JacksonConfig {

    @Bean
    @Primary
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // Register JavaTimeModule to handle LocalDate, LocalDateTime, etc.
        mapper.registerModule(new JavaTimeModule());
        // Serialize dates as ISO-8601 strings, not timestamps
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // Prevent failure when serializing lazy-loaded JPA proxies
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        return mapper;
    }
}
