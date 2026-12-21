package com.example.booksapi;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@WithMockUser(roles = "ADMIN")
class BookApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createsSearchesBorrowsAndReturnsPaginatedBookDtos() throws Exception {
        long authorId = createAuthor("J. R. R. Tolkien");
        long bookId = createBook(authorId, "The Hobbit", "9780306406157", 2);

        mockMvc.perform(get("/api/books")
                .param("page", "0")
                .param("size", "1")
                .param("sortBy", "title")
                .param("direction", "asc"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].authorName").value("J. R. R. Tolkien"))
            .andExpect(jsonPath("$.page.size").value(1));

        mockMvc.perform(get("/api/books/by-author")
                .param("name", "tolkien"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.page.totalElements").value(1));

        mockMvc.perform(get("/api/books/search")
                .param("term", "hobbit"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content[0].isbn").value("9780306406157"));

        mockMvc.perform(post("/api/books/" + bookId + "/borrow")
                .contentType("application/json")
                .content("{\"borrowerName\":\"Asha Kumar\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.bookId").value(bookId));

        mockMvc.perform(get("/api/books/" + bookId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.availableCopies").value(1));
    }

    @Test
    void putUsesVersionAndRejectsStaleUpdateThenDeleteSucceeds() throws Exception {
        long authorId = createAuthor("Ursula Le Guin");
        long bookId = createBook(authorId, "A Wizard of Earthsea", "9780547928228", 1);
        JsonNode before = objectMapper.readTree(
            mockMvc.perform(get("/api/books/" + bookId))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString());
        long originalVersion = before.path("version").asLong();

        mockMvc.perform(put("/api/books/" + bookId)
                .contentType("application/json")
                .content(updateBody(
                    "A Wizard of Earthsea - revised",
                    "9780547928228",
                    authorId,
                    originalVersion)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.version").value(originalVersion + 1));

        mockMvc.perform(put("/api/books/" + bookId)
                .contentType("application/json")
                .content(updateBody(
                    "Stale edit",
                    "9780547928228",
                    authorId,
                    originalVersion)))
            .andExpect(status().isConflict());

        mockMvc.perform(delete("/api/books/" + bookId))
            .andExpect(status().isNoContent());
    }

    @Test
    void validationAndMissingBookReturnClientErrors() throws Exception {
        mockMvc.perform(post("/api/books")
                .contentType("application/json")
                .content("""
                    {"title":"","isbn":"bad","authorId":0,"totalCopies":0}
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.fieldErrors").isArray());

        mockMvc.perform(get("/api/books/999999999"))
            .andExpect(status().isNotFound());
    }

    private long createAuthor(String name) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/authors")
                .contentType("application/json")
                .content("{\"name\":\"" + name + "\"}"))
            .andExpect(status().isCreated())
            .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString())
            .path("id")
            .asLong();
    }

    private long createBook(
            long authorId,
            String title,
            String isbn,
            int totalCopies) throws Exception {
        String request = """
            {
              "title": "%s",
              "isbn": "%s",
              "authorId": %d,
              "totalCopies": %d
            }
            """.formatted(title, isbn, authorId, totalCopies);

        MvcResult result = mockMvc.perform(post("/api/books")
                .contentType("application/json")
                .content(request))
            .andExpect(status().isCreated())
            .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString())
            .path("id")
            .asLong();
    }

    private String updateBody(
            String title,
            String isbn,
            long authorId,
            long version) {
        return """
            {
              "title": "%s",
              "isbn": "%s",
              "authorId": %d,
              "totalCopies": 1,
              "version": %d
            }
            """.formatted(title, isbn, authorId, version);
    }
}
