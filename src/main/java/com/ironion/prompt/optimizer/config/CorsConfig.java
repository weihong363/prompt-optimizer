package com.ironion.prompt.optimizer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Value("#{'${cors.allowed.origins:*}'.split(',')}")
    private List<String> allowedOrigins;

    @Value("${cors.allowed.headers:*}")
    private String allowedHeaders;

    @Value("#{'${cors.allowed.methods:*}'.split(',')}")
    private List<String> allowedMethods;

    @Value("${cors.allow.credentials:true}")
    private boolean allowCredentials;

    @Value("${cors.max.age:3600}")
    private long maxAge;

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        
        // 允许的域名
        if (allowedOrigins != null && !allowedOrigins.isEmpty()) {
            for (String origin : allowedOrigins) {
                String trimmedOrigin = origin.trim();
                config.addAllowedOriginPattern(trimmedOrigin);
            }
        } else {
            config.addAllowedOriginPattern("*");
        }
        
        // 允许的请求头
        config.addAllowedHeader(allowedHeaders);
        
        // 允许的请求方法
        if (allowedMethods != null && !allowedMethods.isEmpty()) {
            for (String method : allowedMethods) {
                String trimmedMethod = method.trim();
                config.addAllowedMethod(trimmedMethod);
            }
        } else {
            config.addAllowedMethod("*");
        }
        
        // 是否允许携带凭证
        config.setAllowCredentials(allowCredentials);
        
        // 最大预检响应时间
        config.setMaxAge(maxAge);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
}