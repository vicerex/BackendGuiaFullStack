package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 1. Debe ser un Bean de configuración
public class CorsConfig {

    @Bean // 2. Debe ser un Bean de Spring
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // 3. Usamos el comodín final para cubrir todos los endpoints
                registry.addMapping("/api/books/**")
                        .allowedOrigins("http://localhost:5173")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // <--- ¡AÑADE OPTIONS!
                        .allowedHeaders("*");
            }
        };
    }
}