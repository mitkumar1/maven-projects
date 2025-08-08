package com.kumar.mithlesh.own.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication(scanBasePackages = {"com.kumar.mithlesh.own.controller", "com.kumar.mithlesh.own.config"})
public class BootWebApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(BootWebApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(BootWebApplication.class);
    }
}
