package com.example.day38.payment;

import java.math.BigDecimal;

public record PaymentReceipt(String provider, BigDecimal amount, String transactionId, String status) {
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String provider;
        private BigDecimal amount;
        private String transactionId;
        private String status;

        public Builder provider(String provider) {
            this.provider = provider;
            return this;
        }

        public Builder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder transactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public PaymentReceipt build() {
            return new PaymentReceipt(provider, amount, transactionId, status);
        }
    }
}
