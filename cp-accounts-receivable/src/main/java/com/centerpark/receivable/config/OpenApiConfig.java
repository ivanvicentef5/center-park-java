package com.centerpark.receivable.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("cp-accounts-receivable API")
                        .description("Microserviço de Contas a Receber — Center-Park-SGE\n\nMensalidades de estacionamento: criação, baixa e gestão.")
                        .version("1.0.0")
                        .contact(new Contact().name("Center-Park-SGE").email("admin@centerpark.com.br"))
                        .license(new License().name("Proprietário")));
    }
}
