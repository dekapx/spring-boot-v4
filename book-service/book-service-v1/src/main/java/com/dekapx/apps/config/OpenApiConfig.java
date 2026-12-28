package com.dekapx.apps.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookServiceOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Book Service API")
                        .description("CRUD API for managing books")
                        .version("v1")
                        .contact(new Contact().name("DeKapx").email("support@dekapxinc.com"))
                        .license(new License().name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(new Server().url("/").description("Current server")));
    }
}
