package adapter;

public class ExternalPaymentGateway {

    public void makeTransaction(double amount) {

        System.out.println(
            "External gateway processed Rs." + amount
        );
    }
}