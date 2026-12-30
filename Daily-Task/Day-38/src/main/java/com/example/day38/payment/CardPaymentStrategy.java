package com.example.day38.payment;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component("card")
public class CardPaymentStrategy implements PaymentStrategy {
    private final PaymentGateway paymentGateway;

    public CardPaymentStrategy(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @Override
    public String pay(BigDecimal amount) {
        return paymentGateway.charge("card", amount);
    }
}
