package com.plantNursery.GardeniaDreams.core.pricing;

import java.math.BigDecimal;

public class FruitBearingPricingStrategy implements PricingStrategy {

    private static final BigDecimal INCREASE_PER_YEAR = new BigDecimal("0.20");
    private static final int DAYS_PER_YEAR = 365;

    @Override
    public BigDecimal calculatePrice(int ageInDays, BigDecimal basePrice) {
        int years = Math.max(0, ageInDays) / DAYS_PER_YEAR;
        BigDecimal multiplier = BigDecimal.ONE.add(INCREASE_PER_YEAR.multiply(BigDecimal.valueOf(years)));
        return basePrice.multiply(multiplier);
    }
}
