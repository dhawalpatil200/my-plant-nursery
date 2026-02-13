package com.plantNursery.GardeniaDreams.core;

import com.plantNursery.GardeniaDreams.core.model.Plant;
import com.plantNursery.GardeniaDreams.core.pricing.PlantPricingProperties;
import com.plantNursery.GardeniaDreams.core.pricing.PricingStrategy;
import com.plantNursery.GardeniaDreams.core.pricing.PricingStrategyFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PlantPriceCalculator {

    private static final int PRICE_SCALE = 2;

    private final PlantPricingProperties pricingProperties;

    public PlantPriceCalculator(PlantPricingProperties pricingProperties) {
        this.pricingProperties = pricingProperties;
    }

    public BigDecimal calculate(Plant plant) {
        BigDecimal basePrice = Boolean.TRUE.equals(plant.isFruitBearing())
                ? pricingProperties.getFruitBearing().getBasePrice()
                : pricingProperties.getNonFruitBearing().getBasePrice();

        int ageInDays = plant.ageInDays() != null ? plant.ageInDays() : 0;

        PricingStrategy strategy = PricingStrategyFactory.getStrategy(plant);
        BigDecimal price = strategy.calculatePrice(ageInDays, basePrice);

        return price.setScale(PRICE_SCALE, RoundingMode.HALF_UP);
    }
}
