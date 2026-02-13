package com.plantNursery.GardeniaDreams.core.pricing;

import java.math.BigDecimal;

public class NonFruitBearingPricingStrategy implements PricingStrategy {

    private static final BigDecimal INCREASE_PER_YEAR = new BigDecimal("0.10");
    private static final BigDecimal DISCOUNT_FOR_OLD_TREES = new BigDecimal("0.80");
    private static final int DAYS_PER_YEAR = 365;
    private static final int AGE_THRESHOLD_YEARS = 10;

    @Override
    public BigDecimal calculatePrice(int ageInDays, BigDecimal basePrice) {
        int years = Math.max(0, ageInDays) / DAYS_PER_YEAR;
        BigDecimal multiplier = BigDecimal.ONE.add(INCREASE_PER_YEAR.multiply(BigDecimal.valueOf(years)));
        BigDecimal price = basePrice.multiply(multiplier);
        if (years > AGE_THRESHOLD_YEARS) {
            price = price.multiply(DISCOUNT_FOR_OLD_TREES);
        }
        return price;
    }
}
