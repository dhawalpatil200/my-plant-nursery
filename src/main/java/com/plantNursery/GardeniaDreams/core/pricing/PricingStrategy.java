package com.plantNursery.GardeniaDreams.core.pricing;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculatePrice(int ageInDays, BigDecimal basePrice);
}
