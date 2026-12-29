package com.example.assignment9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private static final Logger logger = LoggerFactory.getLogger(DemoController.class);
    private final DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/demo")
    public ResponseEntity<String> demo(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            logger.warn("Validation failed: required parameter missing");
            return ResponseEntity.badRequest().body("name is required");
        }
        return ResponseEntity.ok(demoService.greet(name));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleServiceFailure() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Service unavailable");
    }
}
