package com.greencredit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * La classe SwaggerConfig implementa la documentazione Swagger all'interno dell'applicativo GreenCredit
 * @author Alessio Zappalà
 * @version 1.0
 */
@Configuration
@SecurityScheme(
	    name = "basicAuth",
	    type = SecuritySchemeType.HTTP,
	    scheme = "basic"
	)
public class SwaggerConfig {

    @Bean
    OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("GreenCredit CRUD API")
                        .version("1.0")
                        .description("Documentazione Swagger API per l'applicativo GreenCredit")
                        .summary("Swagger"));
    }
}
