package com.example.day38.payment;

import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class FakeThirdPartyGateway {
    public GatewayResult processPayment(String method, BigDecimal total) {
        return new GatewayResult("FAKE-" + method.toUpperCase() + "-" + UUID.randomUUID());
    }

    public record GatewayResult(String transactionId) {
    }
}
