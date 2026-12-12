package com.dekapx.apps.contact.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI contactServiceOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Contact Service API")
                        .description("CRUD API for managing contacts")
                        .version("v1")
                        .contact(new Contact().name("Dekapx").email("support@dekapx.com"))
                        .license(new License().name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(new Server().url("/").description("Current server")));
    }
}
