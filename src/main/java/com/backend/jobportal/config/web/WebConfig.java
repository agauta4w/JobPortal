package com.backend.jobportal.config.web;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer){
        configurer.useMediaTypeParameter(MediaType.parseMediaType("application/vnd.eazyapp+json"), "v")
                .addSupportedVersions("1.0","2.0","3.0")
                .setDefaultVersion("1.0");
    }

    @Override
    public  void configurePathMatch(PathMatchConfigurer configurer){
        configurer.addPathPrefix("/api", c -> true);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173") // Adjust this to your frontend URL
                //.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedMethods("*")      // Allow all HTTP methods
                .allowedHeaders("*")      // Allow all headers
                .exposedHeaders("*")     // Expose all headers to the client
                .allowCredentials(true)
                .maxAge(3600);          // Cache preflight response for 1 hour
    }
}
