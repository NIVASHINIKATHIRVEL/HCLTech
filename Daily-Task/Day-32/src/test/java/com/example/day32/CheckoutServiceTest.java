package com.example.day32;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.clearInvocations;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CheckoutServiceTest {
    private static String productName;
    private double taxRate;

    @Mock
    private PriceRepository priceRepository;

    @InjectMocks
    private CheckoutService checkoutService;

    @BeforeAll
    static void initializeSharedFixture() {
        productName = "Coffee";
    }

    @BeforeEach
    void setUp() {
        taxRate = 0.1;
    }

    @AfterEach
    void clearRecordedInteractions() {
        clearInvocations(priceRepository);
    }

    @Test
    @DisplayName("adds tax to a product price")
    void totalWithTax_returnsPriceIncludingTax() {
        when(priceRepository.findPrice(productName)).thenReturn(10.0);

        double total = checkoutService.totalWithTax(productName, taxRate);

        assertEquals(11.0, total, 0.001);
        verify(priceRepository, times(1)).findPrice(productName);
    }

    @ParameterizedTest(name = "tax rate {0} produces total {1}")
    @CsvSource({"0.0, 10.0", "0.05, 10.5", "0.2, 12.0"})
    @DisplayName("calculates totals for several tax rates")
    void totalWithTax_supportsTaxRates(double taxRate, double expectedTotal) {
        when(priceRepository.findPrice(productName)).thenReturn(10.0);

        double total = checkoutService.totalWithTax(productName, taxRate);

        assertEquals(expectedTotal, total, 0.001);
    }

    @ParameterizedTest
    @MethodSource("productPrices")
    @DisplayName("calculates totals for different products")
    void totalWithTax_usesRequestedProduct(String name, double price, double expectedTotal) {
        when(priceRepository.findPrice(name)).thenReturn(price);

        double total = checkoutService.totalWithTax(name, 0.1);

        assertEquals(expectedTotal, total, 0.001);
    }

    static Stream<Arguments> productPrices() {
        return Stream.of(
                Arguments.of("Tea", 5.0, 5.5),
                Arguments.of("Cake", 20.0, 22.0)
        );
    }

    @Test
    @DisplayName("rejects a tax rate outside the valid range")
    void totalWithTax_invalidTaxRate_throwsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> checkoutService.totalWithTax(productName, 1.5)
        );

        assertAll(
                () -> assertEquals("Tax rate must be between 0 and 1", exception.getMessage()),
                () -> verify(priceRepository, never()).findPrice(productName)
        );
    }

    @Test
    @DisplayName("passes the product name to the repository")
    void totalWithTax_capturesRequestedProductName() {
        ArgumentCaptor<String> productCaptor = ArgumentCaptor.forClass(String.class);

        checkoutService.totalWithTax(productName, taxRate);

        verify(priceRepository).findPrice(productCaptor.capture());
        assertEquals(productName, productCaptor.getValue());
    }

    @Test
    @DisplayName("returns repository failures to the caller")
    void totalWithTax_repositoryFails_throwsException() {
        when(priceRepository.findPrice(productName))
                .thenThrow(new IllegalStateException("Price lookup failed"));

        assertThrows(
                IllegalStateException.class,
                () -> checkoutService.totalWithTax(productName, taxRate)
        );
    }

    @Test
    @DisplayName("uses BDDMockito to look up a product price")
    void totalWithTax_usesBddMockito() {
        given(priceRepository.findPrice("Juice")).willReturn(4.0);

        double total = checkoutService.totalWithTax("Juice", 0.25);

        assertEquals(5.0, total, 0.001);
        verify(priceRepository).findPrice("Juice");
    }

    @Test
    @DisplayName("does not look up a price when the tax rate is invalid")
    void totalWithTax_invalidRate_doesNotCallRepository() {
        assertThrows(
                IllegalArgumentException.class,
                () -> checkoutService.totalWithTax(productName, -0.1)
        );

        verify(priceRepository, never()).findPrice(productName);
    }
}
