package com.example.day38.payment;

import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class PaymentProviderFactory {
    private final Map<String, PaymentStrategy> strategies;

    public PaymentProviderFactory(Map<String, PaymentStrategy> strategies) {
        this.strategies = strategies;
    }

    public PaymentStrategy getStrategy(String provider) {
        PaymentStrategy strategy = strategies.get(provider.toLowerCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment provider: " + provider);
        }
        return strategy;
    }
}
