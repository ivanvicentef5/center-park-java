package com.centerpark.payable.config; import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.*; import org.springframework.context.annotation.*;
@Configuration public class OpenApiConfig {
    @Bean public OpenAPI openAPI() { return new OpenAPI().info(new Info().title("cp-accounts-payable API").description("Microserviço de Contas a Pagar — Center-Park-SGE").version("1.0.0").contact(new Contact().name("Center-Park-SGE").email("admin@centerpark.com.br")).license(new License().name("Proprietário"))); }
}
