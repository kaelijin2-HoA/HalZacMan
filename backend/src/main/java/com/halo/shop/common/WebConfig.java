package com.halo.shop.common;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
import java.util.*;

@Configuration public class WebConfig implements WebMvcConfigurer {
    public void addCorsMappings(CorsRegistry registry) {
        String defaults = "http://localhost:3000,http://localhost:3001,http://127.0.0.1:3000,http://127.0.0.1:3001";
        String configured = System.getenv().getOrDefault("FRONTEND_URLS", defaults);
        List<String> origins = new ArrayList<>();
        for (String origin : configured.split(",")) {
            if (!origin.trim().isEmpty()) origins.add(origin.trim());
        }
        // 기존 Docker Compose의 단일 FRONTEND_URL 설정도 계속 지원한다.
        String legacyOrigin = System.getenv("FRONTEND_URL");
        if (legacyOrigin != null && !legacyOrigin.trim().isEmpty()) origins.add(legacyOrigin.trim());

        registry.addMapping("/api/**")
                .allowedOrigins(origins.toArray(new String[0]))
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}
