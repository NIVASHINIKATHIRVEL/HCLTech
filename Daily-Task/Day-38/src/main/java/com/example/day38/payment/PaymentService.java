package com.example.day38.payment;

import java.math.BigDecimal;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentProviderFactory providerFactory;

    public PaymentService(PaymentProviderFactory providerFactory) {
        this.providerFactory = providerFactory;
    }

    public PaymentReceipt pay(String provider, BigDecimal amount) {
        String transactionId = providerFactory.getStrategy(provider).pay(amount);
        return PaymentReceipt.builder()
                .provider(provider.toLowerCase(Locale.ROOT))
                .amount(amount)
                .transactionId(transactionId)
                .status("SUCCESS")
                .build();
    }
}
