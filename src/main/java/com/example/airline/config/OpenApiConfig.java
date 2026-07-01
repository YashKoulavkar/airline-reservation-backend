package com.example.airline.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Airline Reservation System API")
                        .version("1.0")
                        .description("REST API backend for managing users, tracking available flights, and processing bookings natively.")
                        .contact(new Contact()
                                .name("Developer Support")
                                .email("support@example.com")));
    }
}