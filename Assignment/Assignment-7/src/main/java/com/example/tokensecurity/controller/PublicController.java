package com.example.tokensecurity.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

    @GetMapping("/api/public/info")
    public Map<String, String> info() {
        return Map.of("message", "This endpoint is public");
    }
}
