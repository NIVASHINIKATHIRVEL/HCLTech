package com.example.assignment9;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class LoggingMonitoringApplicationTest {

    @Autowired private MockMvc mockMvc;

    @Test
    void acceptsValidCorrelationIdAndReturnsDemoGreeting() throws Exception {
        mockMvc.perform(get("/demo").param("name", "Sam").header("X-Correlation-ID", "req-123"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Correlation-ID", "req-123"))
                .andExpect(content().string("Hello, Sam"));
    }

    @Test
    void reportsValidationFailureWithoutEchoingSubmittedValue() throws Exception {
        mockMvc.perform(get("/demo").param("name", ""))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("name is required"));
    }

    @Test
    void reportsServiceFailureWithoutExposingExceptionDetails() throws Exception {
        mockMvc.perform(get("/demo").param("name", "fail"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(content().string("Service unavailable"));
    }

    @Test
    void replacesInvalidCorrelationId() throws Exception {
        mockMvc.perform(get("/demo").param("name", "Sam").header("X-Correlation-ID", "sam@example.com"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Correlation-ID", matchesPattern("[0-9a-f-]{36}")));
    }
}
