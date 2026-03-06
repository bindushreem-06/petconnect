package com.example.petconnect.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;

import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.media.StringSchema;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI petConnectOpenAPI() {

        final String securitySchemeName = "BearerAuth";

        return new OpenAPI()

                .info(new Info()
                        .title("PetConnect API")
                        .description("API documentation for PetConnect application")
                        .version("1.0"))

                .components(new Components()

                        // JWT Authentication
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT"))

                        // Idempotency Key header
                        .addParameters("Idempotency-Key",
                                new Parameter()
                                        .in("header")
                                        .name("Idempotency-Key")
                                        .description("Unique key to prevent duplicate requests")
                                        .required(false)
                                        .schema(new StringSchema()))
                )

                // Apply JWT globally
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName));
    }
}