package com.hcl.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    private final AppProperties appProperties;

    public AppController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot Fundamentals!";
    }

    @GetMapping("/app-info")
    public AppProperties getAppInfo() {
        return appProperties;
    }
}