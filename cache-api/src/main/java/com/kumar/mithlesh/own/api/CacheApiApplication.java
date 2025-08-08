package com.kumar.mithlesh.own.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CacheApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(CacheApiApplication.class, args);
    }
}
