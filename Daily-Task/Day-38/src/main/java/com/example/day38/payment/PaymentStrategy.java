package com.example.day38.payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    String pay(BigDecimal amount);
}
