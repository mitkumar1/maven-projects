package com.kumar.mithlesh.own.api.components;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public CacheProvider cacheProvider() {
        return new CacheProvider();
    }
}
