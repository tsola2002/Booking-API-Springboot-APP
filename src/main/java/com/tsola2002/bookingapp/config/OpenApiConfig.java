package com.tsola2002.bookingapp.config;


import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookingApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Event Booking API")
                        .description("REST API for managing events and bookings. Supports event creation, seat booking, cancellation, and validation rules.")
                        .version("1.0.0"))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Repository")
                        .url("https://github.com/tsola2002/Booking-API-Springboot-APP.git"));
    }
}
