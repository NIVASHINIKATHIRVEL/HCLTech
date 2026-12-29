package com.example.assignment9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public String greet(String name) {
        if ("fail".equalsIgnoreCase(name)) {
            IllegalStateException exception =
                    new IllegalStateException("Simulated downstream service failure");
            logger.error("Service failure: downstream service unavailable", exception);
            throw exception;
        }
        return "Hello, " + name;
    }
}
