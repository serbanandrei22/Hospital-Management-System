package com.example.hospital.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final StorageModeInterceptor storageModeInterceptor;

    public WebConfig(StorageModeInterceptor storageModeInterceptor) {
        this.storageModeInterceptor = storageModeInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(storageModeInterceptor)
                .excludePathPatterns("/select-storage", "/error", "/css/**", "/js/**");
    }
}