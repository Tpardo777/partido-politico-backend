package com.partido.entrypoint.rest.v1.documentation;


import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI api() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Partido Político y Gestion de Usuarios")
                        .version("1.0")
                        .description("Documentación de la API Hexagonal"));
    }
}

