package com.example.day38.payment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PaymentServiceTest {
    @Test
    void createsReceiptUsingSelectedStrategy() {
        PaymentStrategy cardStrategy = amount -> "tx-123";
        PaymentService service = new PaymentService(
                new PaymentProviderFactory(Map.of("card", cardStrategy)));

        PaymentReceipt receipt = service.pay("CARD", new BigDecimal("25.50"));

        assertEquals("card", receipt.provider());
        assertEquals(new BigDecimal("25.50"), receipt.amount());
        assertEquals("tx-123", receipt.transactionId());
        assertEquals("SUCCESS", receipt.status());
    }

    @Test
    void rejectsUnknownProvider() {
        PaymentProviderFactory factory = new PaymentProviderFactory(Map.of());

        assertThrows(IllegalArgumentException.class, () -> factory.getStrategy("cash"));
    }
}
