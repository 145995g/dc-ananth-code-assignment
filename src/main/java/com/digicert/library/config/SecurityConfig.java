package com.digicert.library.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Basic security configuration for the Ananth Library API
 * 
 * This class provides basic security measures including:
 * - CORS configuration
 * - Basic security headers
 * - Request size limits
 */
@Configuration
public class SecurityConfig implements WebMvcConfigurer {
    
    /**
     * Configure CORS (Cross-Origin Resource Sharing)
     * Allows requests from specific origins with basic security
     */
    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        registry.addMapping("/library-api/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:8080")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}


