package com.example.tokensecurity;

import com.example.tokensecurity.security.JwtService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityEndpointTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtService jwtService;

    @Test
    void publicEndpointWorksWithoutToken() throws Exception {
        mockMvc.perform(get("/api/public/info"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("This endpoint is public"));
    }

    @Test
    void protectedEndpointNeedsToken() throws Exception {
        mockMvc.perform(get("/api/admin/reports"))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.status").value(401));
    }

    @Test
    void adminAndStudentRolesAreEnforced() throws Exception {
        String adminToken = login("test-admin", "TestAdmin123!");
        String studentToken = login("test-student", "TestStudent123!");

        mockMvc.perform(get("/api/admin/reports")
                .header("Authorization", "Bearer " + adminToken))
            .andExpect(status().isOk());
        mockMvc.perform(get("/api/admin/reports")
                .header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/student/profile")
                .header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isOk());
        mockMvc.perform(get("/api/student/profile")
                .header("Authorization", "Bearer " + adminToken))
            .andExpect(status().isForbidden());
    }

    @Test
    void accessTokenExpiresAfterFiveMinutes() throws Exception {
        String token = login("test-student", "TestStudent123!");
        var claims = jwtService.parse(token);
        long seconds = claims.getExpiration().toInstant().getEpochSecond()
            - claims.getIssuedAt().toInstant().getEpochSecond();
        assertEquals(300, seconds);
    }

    @Test
    void tamperedTokenIsRejected() throws Exception {
        String token = login("test-admin", "TestAdmin123!");
        int last = token.length() - 1;
        char replacement = token.charAt(last) == 'A' ? 'B' : 'A';
        String tamperedToken = token.substring(0, last) + replacement;

        mockMvc.perform(get("/api/admin/reports")
                .header("Authorization", "Bearer " + tamperedToken))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.error").value("Unauthorized"));
    }

    private String login(String username, String password) throws Exception {
        MvcResult result = mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"%s","password":"%s"}
                    """.formatted(username, password)))
            .andExpect(status().isOk())
            .andReturn();
        JsonNode response = objectMapper.readTree(result.getResponse().getContentAsString());
        return response.path("accessToken").asText();
    }
}
