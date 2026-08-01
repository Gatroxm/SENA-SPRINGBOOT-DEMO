package com.gatroxm.senaspringboot.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "SENA SPRINGBOOT DEMO",
                version = "1.0.0",
                description = "API REST de ejemplo construida con Spring Boot 3, Spring Data JPA, Hibernate y SQL Server. Evidencia SENA by GatroxM.dev.",
                contact = @Contact(name = "GatroxM.dev", url = "https://gatroxm.dev")
        ),
        servers = @Server(url = "http://localhost:8080", description = "Servidor local")
)
public class OpenApiConfig {
}
