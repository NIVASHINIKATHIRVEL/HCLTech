package com.example.booksapi;

import com.example.booksapi.entity.AppUser;
import com.example.booksapi.entity.Role;
import com.example.booksapi.repository.AppUserRepository;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SecurityIntegrationTest {

    private static final String USER_PASSWORD = "reader-password";
    private static final String ADMIN_PASSWORD = "admin-password";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void createUsers() {
        userRepository.save(new AppUser(
            "reader", passwordEncoder.encode(USER_PASSWORD), Role.USER));
        userRepository.save(new AppUser(
            "admin", passwordEncoder.encode(ADMIN_PASSWORD), Role.ADMIN));
    }

    @Test
    void unauthenticatedRequestReturnsJson401() throws Exception {
        mockMvc.perform(get("/api/books"))
            .andExpect(status().isUnauthorized())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(401))
            .andExpect(jsonPath("$.error").value("Unauthorized"));
    }

    @Test
    void invalidCredentialsAlsoReturnJson401() throws Exception {
        mockMvc.perform(get("/api/books")
                .header("Authorization", basic("reader", "wrong-password")))
            .andExpect(status().isUnauthorized())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(401))
            .andExpect(jsonPath("$.error").value("Unauthorized"));
    }

    @Test
    void userCanReadButCannotWrite() throws Exception {
        mockMvc.perform(get("/api/books").header("Authorization", basic("reader", USER_PASSWORD)))
            .andExpect(status().isOk());

        mockMvc.perform(post("/api/authors")
                .header("Authorization", basic("reader", USER_PASSWORD))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New author\"}"))
            .andExpect(status().isForbidden())
            .andExpect(jsonPath("$.status").value(403))
            .andExpect(jsonPath("$.error").value("Forbidden"));
    }

    @Test
    void adminCanWrite() throws Exception {
        mockMvc.perform(post("/api/authors")
                .header("Authorization", basic("admin", ADMIN_PASSWORD))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New author\"}"))
            .andExpect(status().isCreated());
    }

    @Test
    void registrationStoresBcryptAndAlwaysAssignsUserRole() throws Exception {
        String password = "new-reader-password";

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"new-reader","password":"%s"}
                    """.formatted(password)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.role").value("USER"));

        AppUser registered = userRepository.findByUsername("new-reader").orElseThrow();
        assertNotEquals(password, registered.getPasswordHash());
        assertTrue(passwordEncoder.matches(password, registered.getPasswordHash()));
        assertEquals(Role.USER, registered.getRole());
    }

    private String basic(String username, String password) {
        String credentials = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(
            credentials.getBytes(StandardCharsets.UTF_8));
    }
}
