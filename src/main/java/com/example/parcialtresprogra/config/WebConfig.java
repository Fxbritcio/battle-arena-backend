package com.example.parcialtresprogra.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Expone la carpeta de subidas (fotos de perfil) como archivos estaticos
 * accesibles en http://host:puerto/uploads/... para que la app Flutter
 * pueda mostrarlas directamente con Image.network(...).
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String normalizado = uploadDir.replace("\\", "/");
        String location = "file:" + (normalizado.endsWith("/") ? normalizado : normalizado + "/");
        registry.addResourceHandler("/uploads/**").addResourceLocations(location);
    }
}
