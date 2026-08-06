package com.halo.shop.common;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
@Configuration public class WebConfig implements WebMvcConfigurer {
    public void addCorsMappings(CorsRegistry registry){registry.addMapping("/api/**").allowedOrigins(System.getenv().getOrDefault("FRONTEND_URL","http://localhost:3000")).allowedMethods("GET","POST","PUT","DELETE","OPTIONS");}
}
