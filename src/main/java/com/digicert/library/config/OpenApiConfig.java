package com.digicert.library.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI configuration for the Library API
 * 
 * This configuration sets up the OpenAPI documentation
 * using the external openapi.yaml file.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ananth Library API")
                        .version("1.0.0")
                        .description("A RESTful API for managing a digital library with comprehensive CRUD operations for books")
                        .contact(new Contact()
                                .name("Ananth Library Team")
                                .email("library@ananth.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
