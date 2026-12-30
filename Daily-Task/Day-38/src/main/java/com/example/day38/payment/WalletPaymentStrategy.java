package com.example.day38.payment;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component("wallet")
public class WalletPaymentStrategy implements PaymentStrategy {
    private final PaymentGateway paymentGateway;

    public WalletPaymentStrategy(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @Override
    public String pay(BigDecimal amount) {
        return paymentGateway.charge("wallet", amount);
    }
}
