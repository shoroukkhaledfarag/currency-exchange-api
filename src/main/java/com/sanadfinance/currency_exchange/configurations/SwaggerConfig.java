package com.sanadfinance.currency_exchange.configurations;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI currencyApiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("Currency Exchange API")
                        .description("API for managing currencies")
                        .version("1.0.0"));
    }

    @Bean
    public GroupedOpenApi currencyApiGroup() {
        return GroupedOpenApi.builder()
                .group("currency-api")
                .pathsToMatch("/api/v1/currencies/**")
                .build();
    }
}
