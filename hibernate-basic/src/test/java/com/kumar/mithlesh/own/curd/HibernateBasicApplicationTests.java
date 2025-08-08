package com.kumar.mithlesh.own.curd;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootTest(classes = com.kumar.mithlesh.own.curd.HibernateBasicApplication.class)
class HibernateBasicApplicationTests {
    @MockBean
    private SecurityFilterChain securityFilterChain;
    @org.junit.jupiter.api.Test
    void contextLoads() {
    }
}
