package com.example.day38.payment;

import java.math.BigDecimal;

public interface PaymentGateway {
    String charge(String provider, BigDecimal amount);
}
