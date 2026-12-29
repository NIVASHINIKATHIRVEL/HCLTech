package com.example.booksapi;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.booksapi.logging.EmailMaskingMessageJsonProvider;
import ch.qos.logback.classic.spi.LoggingEvent;
import com.fasterxml.jackson.core.JsonFactory;
import java.io.StringWriter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BooksApiObservabilityTest {

    @Autowired private MockMvc mockMvc;

    @Test
    void preservesValidCorrelationIdInResponse() throws Exception {
        mockMvc.perform(get("/books").header("X-Correlation-ID", "test-request-123"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Correlation-ID", "test-request-123"));
    }

    @Test
    void replacesInvalidCorrelationId() throws Exception {
        mockMvc.perform(get("/books").header("X-Correlation-ID", "person@example.com"))
                .andExpect(status().isOk())
                .andExpect(header().string("X-Correlation-ID", matchesPattern("[0-9a-f-]{36}")));
    }

    @Test
    void exposesHealthMetricsAndCustomBooksHealth() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.components.books.status").value("UP"));

        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isOk());
    }

    @Test
    void masksEmailAddressesInStructuredLogMessage() throws Exception {
        LoggingEvent event = new LoggingEvent();
        event.setMessage("contact Person@Example.com now");
        StringWriter output = new StringWriter();

        try (var generator = new JsonFactory().createGenerator(output)) {
            generator.writeStartObject();
            new EmailMaskingMessageJsonProvider().writeTo(generator, event);
            generator.writeEndObject();
        }

        org.junit.jupiter.api.Assertions.assertEquals(
                "{\"message\":\"contact [REDACTED_EMAIL] now\"}", output.toString());
    }
}
