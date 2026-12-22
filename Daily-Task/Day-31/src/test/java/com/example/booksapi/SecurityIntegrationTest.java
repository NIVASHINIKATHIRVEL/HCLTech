package com.example.booksapi;

import com.example.booksapi.entity.AppUser;
import com.example.booksapi.entity.Role;
import com.example.booksapi.repository.AppUserRepository;
import com.example.booksapi.security.JwtService;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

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

    @Autowired
    private JwtService jwtService;

    @Autowired
    private ObjectMapper objectMapper;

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
    void loginIssuesAccessTokenThatExpiresInFiveMinutes() throws Exception {
        JsonNode tokens = login("reader", USER_PASSWORD);
        Claims claims = jwtService.parse(tokens.path("accessToken").asString());

        assertEquals(300, tokens.path("expiresIn").asLong());
        assertEquals(
            300,
            claims.getExpiration().toInstant().getEpochSecond()
                - claims.getIssuedAt().toInstant().getEpochSecond());
    }

    @Test
    void invalidLoginReturnsJson401() throws Exception {
        mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"reader","password":"wrong-password"}
                    """))
            .andExpect(status().isUnauthorized())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.status").value(401))
            .andExpect(jsonPath("$.error").value("Unauthorized"));
    }

    @Test
    void refreshRotatesTokenAndNewAccessTokenWorks() throws Exception {
        JsonNode firstTokens = login("reader", USER_PASSWORD);
        String oldRefreshToken = firstTokens.path("refreshToken").asString();

        MvcResult refreshResult = mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\":\"" + oldRefreshToken + "\"}"))
            .andExpect(status().isOk())
            .andReturn();
        JsonNode refreshedTokens = objectMapper.readTree(
            refreshResult.getResponse().getContentAsString());
        assertNotEquals(oldRefreshToken, refreshedTokens.path("refreshToken").asString());

        mockMvc.perform(get("/api/books")
                .header("Authorization", "Bearer " + refreshedTokens.path("accessToken").asString()))
            .andExpect(status().isOk());

        mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\":\"" + oldRefreshToken + "\"}"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void logoutRevokesRefreshToken() throws Exception {
        JsonNode tokens = login("reader", USER_PASSWORD);
        String refreshToken = tokens.path("refreshToken").asString();

        mockMvc.perform(post("/api/auth/logout")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
            .andExpect(status().isNoContent());

        mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void tamperedAccessAndRefreshTokensAreRejected() throws Exception {
        JsonNode tokens = login("reader", USER_PASSWORD);
        String accessToken = tamper(tokens.path("accessToken").asString());
        String refreshToken = tamper(tokens.path("refreshToken").asString());

        mockMvc.perform(get("/api/books")
                .header("Authorization", "Bearer " + accessToken))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.error").value("Unauthorized"));

        mockMvc.perform(post("/api/auth/refresh")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"refreshToken\":\"" + refreshToken + "\"}"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void jwtRoleStillControlsReadAndWriteAccess() throws Exception {
        JsonNode readerTokens = login("reader", USER_PASSWORD);
        String readerAccess = readerTokens.path("accessToken").asString();

        mockMvc.perform(get("/api/books").header("Authorization", "Bearer " + readerAccess))
            .andExpect(status().isOk());
        mockMvc.perform(post("/api/authors")
                .header("Authorization", "Bearer " + readerAccess)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New author\"}"))
            .andExpect(status().isForbidden())
            .andExpect(jsonPath("$.status").value(403));

        JsonNode adminTokens = login("admin", ADMIN_PASSWORD);
        mockMvc.perform(post("/api/authors")
                .header("Authorization", "Bearer " + adminTokens.path("accessToken").asString())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"New author\"}"))
            .andExpect(status().isCreated());
    }

    @Test
    void registrationStillStoresBcryptAndAssignsUserRole() throws Exception {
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

    private JsonNode login(String username, String password) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"%s","password":"%s"}
                    """.formatted(username, password)))
            .andExpect(status().isOk())
            .andReturn();
        return objectMapper.readTree(result.getResponse().getContentAsString());
    }

    private String tamper(String token) {
        int last = token.length() - 1;
        char replacement = token.charAt(last) == 'A' ? 'B' : 'A';
        return token.substring(0, last) + replacement;
    }
}
