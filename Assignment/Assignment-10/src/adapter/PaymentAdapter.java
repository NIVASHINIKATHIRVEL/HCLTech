package adapter;

import strategy.PaymentStrategy;

public class PaymentAdapter implements PaymentStrategy {

    private ExternalPaymentGateway gateway;

    public PaymentAdapter(ExternalPaymentGateway gateway) {

        this.gateway = gateway;
    }

    @Override
    public void pay(double amount) {

        gateway.makeTransaction(amount);
    }
}