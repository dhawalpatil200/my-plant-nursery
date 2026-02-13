package com.plantNursery.GardeniaDreams.core.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertTrue;

class NonFruitBearingPricingStrategyTest {

    private final NonFruitBearingPricingStrategy strategy = new NonFruitBearingPricingStrategy();

    @Test
    void calculatePrice_shouldReturnBasePrice_whenZeroYears() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(0, basePrice);
        assertTrue(price.compareTo(new BigDecimal("100")) == 0);
    }

    @Test
    void calculatePrice_shouldReturnBasePricePlus10Percent_whenOneYear() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(365, basePrice);
        assertTrue(price.compareTo(new BigDecimal("110")) == 0);
    }

    @Test
    void calculatePrice_shouldReturnDoubleBasePrice_whenTenYears_noDiscount() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(10 * 365, basePrice);
        assertTrue(price.compareTo(new BigDecimal("200")) == 0);
    }

    @Test
    void calculatePrice_shouldApply20PercentDiscount_whenOlderThanTenYears() {
        BigDecimal basePrice = new BigDecimal("100");
        // 11 years: 100 * (1 + 0.10 * 11) = 100 * 2.10 = 210, then 210 * 0.80 = 168
        BigDecimal price = strategy.calculatePrice(11 * 365, basePrice);
        assertTrue(price.compareTo(new BigDecimal("168")) == 0);
    }

    @Test
    void calculatePrice_shouldTreatNegativeAgeAsZero() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(-100, basePrice);
        assertTrue(price.compareTo(new BigDecimal("100")) == 0);
    }
}
