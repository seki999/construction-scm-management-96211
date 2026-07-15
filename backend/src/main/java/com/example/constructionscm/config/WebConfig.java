package com.example.constructionscm.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** SPA 開発サーバーとの接続と mock role 適用範囲を構成する。 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final MockRoleInterceptor mockRoleInterceptor;

    public WebConfig(MockRoleInterceptor mockRoleInterceptor) { this.mockRoleInterceptor = mockRoleInterceptor; }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**").allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "OPTIONS").allowedHeaders("*");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(mockRoleInterceptor).addPathPatterns("/api/**");
    }
}

