package com.partido.Config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Permitir peticiones desde React (5173) hacia Spring Boot (8080)
        registry.addMapping("/auth/**") 
                .allowedOrigins("http://localhost:5173") 
                .allowedMethods("POST")
                .allowedHeaders("*")
                .allowCredentials(true);
        
        // También agrega el mapeo para futuras APIs de Partidos
        registry.addMapping("/api/**") 
                .allowedOrigins("http://localhost:5173") 
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}