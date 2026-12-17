package com.example.books_api;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BooksApiDocumentationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createsBookUsingRequestAndResponseDtos() throws Exception {
        MvcResult authorResult = mockMvc.perform(post("/authors")
                .contentType("application/json")
                .content("{\"name\":\"J. R. R. Tolkien\"}"))
            .andExpect(status().isCreated())
            .andReturn();

        JsonNode author = objectMapper.readTree(
            authorResult.getResponse().getContentAsString());
        long authorId = author.path("id").asLong();

        mockMvc.perform(post("/books")
                .param("authorId", Long.toString(authorId))
                .contentType("application/json")
                .content("""
                    {
                      "title": "The Hobbit",
                      "author": "J. R. R. Tolkien",
                      "isbn": "978-0-547-92822-7"
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("The Hobbit"))
            .andExpect(jsonPath("$.isbn").value("978-0-547-92822-7"))
            .andExpect(jsonPath("$.authorId").value(authorId));
    }

    @Test
    void invalidBookRequestReturnsProblemDetailWithFieldErrors() throws Exception {
        mockMvc.perform(post("/books")
                .param("authorId", "1")
                .contentType("application/json")
                .content("""
                    {"title":"","author":"J. R. R. Tolkien","isbn":"9780547928228"}
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.title").value("Request validation failed"))
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.fieldErrors[0].field").value("title"))
            .andExpect(jsonPath("$.fieldErrors[1].field").value("isbn"));
    }

    @Test
    void openApiDocumentIsAvailableAndExported() throws Exception {
        MvcResult result = mockMvc.perform(get("/v3/api-docs"))
            .andExpect(status().isOk())
            .andReturn();

        JsonNode document = objectMapper.readTree(
            result.getResponse().getContentAsString());
        org.junit.jupiter.api.Assertions.assertTrue(
            document.path("openapi").asText().startsWith("3."));
        org.junit.jupiter.api.Assertions.assertTrue(
            document.path("paths").has("/books"));

        Files.writeString(
            Path.of("openapi.json"),
            objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(document));
    }
}
