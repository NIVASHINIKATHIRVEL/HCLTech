package com.example.tokensecurity.controller;

import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/api/admin/reports")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> reports() {
        return Map.of("message", "Admin reports");
    }
}
