package com.example.day38.payment;

import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class PaymentApiTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void processesPaymentThroughNamedStrategyAndGatewayAdapter() throws Exception {
        mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"provider\":\"card\",\"amount\":25.50}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.provider").value("card"))
                .andExpect(jsonPath("$.transactionId").value(startsWith("FAKE-CARD-")))
                .andExpect(jsonPath("$.status").value("SUCCESS"));
    }

    @Test
    void returnsBadRequestForUnknownProvider() throws Exception {
        mockMvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"provider\":\"cash\",\"amount\":25.50}"))
                .andExpect(status().isBadRequest());
    }
}
