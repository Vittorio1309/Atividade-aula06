package com.saas.contatoapiserver.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Contatos")
                        .version("1.0")
                        .description("Sistema de Cadastro de Contatos - Spring Data JPA")
                        .contact(new Contact()
                                .name("SAAS")
                                .email("contato@saas.com")));
    }
}
