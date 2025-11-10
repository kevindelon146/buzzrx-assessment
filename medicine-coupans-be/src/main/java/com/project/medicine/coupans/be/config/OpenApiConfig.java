package com.project.medicine.coupans.be.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    private static final String API_KEY_NAME = "X-API-KEY";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Medicine Coupons API")
                        .version("v1")
                        .description("API for managing drugs, pharmacies, coupons and get price quotes")
                        .contact(new Contact().name("My Pharmacy").email("info@mypharmacy.com"))
                        .license(new License().name("Default").identifier("MIT"))
                )
                .externalDocs(new ExternalDocumentation().description("Project docs").url("https://medicine-coupans.com"))
                .addSecurityItem(new SecurityRequirement().addList(API_KEY_NAME))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes(API_KEY_NAME, new SecurityScheme()
                                .name(API_KEY_NAME)
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .description("Enter the API key provided for this project")
                        )
                );
    }
}
