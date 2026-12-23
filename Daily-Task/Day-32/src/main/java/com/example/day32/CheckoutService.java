package com.example.day32;

public class CheckoutService {
    private final PriceRepository priceRepository;

    public CheckoutService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    public double totalWithTax(String productName, double taxRate) {
        if (taxRate < 0 || taxRate > 1) {
            throw new IllegalArgumentException("Tax rate must be between 0 and 1");
        }
        return priceRepository.findPrice(productName) * (1 + taxRate);
    }
}
