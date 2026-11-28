
package com.brotherhood.VestisExpress.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        // Origens autorizadas a acessar o backend do Vestis Express.
        // Mantemos os endereços locais para continuar testando no computador.
        // Adicionamos o domínio público do frontend hospedado no Render.
        String[] origensDoSite = {
                "http://localhost:5500",
                "http://127.0.0.1:5500",
                "https://vestisexpress-frontend.onrender.com"
        };

        registry.addMapping("/**")
                .allowedOrigins(origensDoSite)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
