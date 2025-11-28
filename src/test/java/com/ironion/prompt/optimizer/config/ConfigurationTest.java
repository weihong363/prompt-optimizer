package com.ironion.prompt.optimizer.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.filter.CorsFilter;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class CorsConfigTest {

    @Test
    void corsFilter_shouldCreateBean() {
        // Given
        CorsConfig corsConfig = new CorsConfig();

        // When
        CorsFilter corsFilter = corsConfig.corsFilter();

        // Then
        assertNotNull(corsFilter);
    }
}

