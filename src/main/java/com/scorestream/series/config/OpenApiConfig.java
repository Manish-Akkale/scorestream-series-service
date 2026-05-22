package com.scorestream.team.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI teamServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Team Service API")
                        .description("REST API for managing team master data")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("ScoreStream")
                                .email("support@scorestream.com"))
                        .license(new License()
                                .name("Internal Use")))
                .externalDocs(new ExternalDocumentation()
                        .description("ScoreStream Team Service Documentation"));
    }
}