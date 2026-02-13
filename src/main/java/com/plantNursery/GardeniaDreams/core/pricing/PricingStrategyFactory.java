package com.plantNursery.GardeniaDreams.core.pricing;

import com.plantNursery.GardeniaDreams.core.model.Plant;

public class PricingStrategyFactory {

    public static PricingStrategy getStrategy(Plant plant) {
        return Boolean.TRUE.equals(plant.isFruitBearing())
                ? new FruitBearingPricingStrategy()
                : new NonFruitBearingPricingStrategy();
    }
}
