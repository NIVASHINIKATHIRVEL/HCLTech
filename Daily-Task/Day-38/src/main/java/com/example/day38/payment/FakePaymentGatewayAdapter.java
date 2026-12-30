package com.example.day38.payment;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class FakePaymentGatewayAdapter implements PaymentGateway {
    private final FakeThirdPartyGateway thirdPartyGateway;

    public FakePaymentGatewayAdapter(FakeThirdPartyGateway thirdPartyGateway) {
        this.thirdPartyGateway = thirdPartyGateway;
    }

    @Override
    public String charge(String provider, BigDecimal amount) {
        return thirdPartyGateway.processPayment(provider, amount).transactionId();
    }
}
