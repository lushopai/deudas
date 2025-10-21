package com.luis.yanez.deudas.gestor_deudas.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configura CORS (Cross-Origin Resource Sharing) para permitir que el 
     * frontend de Ionic (corriendo en orígenes diferentes) pueda consumir esta API.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // Aplica esta regla solo a nuestra API
            .allowedOrigins(
                "http://localhost:8100",  // Para 'ionic serve' en el navegador
                "http://localhost",       // Para Capacitor en Android
                "capacitor://localhost"   // Para Capacitor en iOS
            )
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Métodos permitidos
            .allowedHeaders("*"); // Permite cualquier cabecera (como Authorization, etc)
    }
}