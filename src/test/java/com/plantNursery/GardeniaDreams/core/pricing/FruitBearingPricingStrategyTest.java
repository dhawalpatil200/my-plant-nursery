package com.plantNursery.GardeniaDreams.core.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FruitBearingPricingStrategyTest {

    private final FruitBearingPricingStrategy strategy = new FruitBearingPricingStrategy();

    @Test
    void calculatePrice_shouldReturnBasePrice_whenZeroYears() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(0, basePrice);
        assertTrue(price.compareTo(new BigDecimal("100")) == 0);
    }

    @Test
    void calculatePrice_shouldReturnBasePrice_whenLessThanOneYear() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(364, basePrice);
        assertTrue(price.compareTo(new BigDecimal("100")) == 0);
    }

    @Test
    void calculatePrice_shouldReturnBasePricePlus20Percent_whenOneYear() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(365, basePrice);
        assertTrue(price.compareTo(new BigDecimal("120")) == 0);
    }

    @Test
    void calculatePrice_shouldReturnDoubleBasePrice_whenFiveYears() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(5 * 365, basePrice);
        assertTrue(price.compareTo(new BigDecimal("200")) == 0);
    }

    @Test
    void calculatePrice_shouldTreatNegativeAgeAsZero() {
        BigDecimal basePrice = new BigDecimal("100");
        BigDecimal price = strategy.calculatePrice(-100, basePrice);
        assertTrue(price.compareTo(new BigDecimal("100")) == 0);
    }
}
