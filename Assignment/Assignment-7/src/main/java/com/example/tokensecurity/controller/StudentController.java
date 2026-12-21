package com.example.tokensecurity.controller;

import java.security.Principal;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/api/student/profile")
    @PreAuthorize("hasRole('STUDENT')")
    public Map<String, String> profile(Principal principal) {
        return Map.of("username", principal.getName(), "message", "Student profile");
    }
}
