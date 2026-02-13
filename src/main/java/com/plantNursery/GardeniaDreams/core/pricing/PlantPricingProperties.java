package com.plantNursery.GardeniaDreams.core.pricing;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;

@ConfigurationProperties(prefix = "plant.pricing")
@Data
public class PlantPricingProperties {

    private FruitBearing fruitBearing = new FruitBearing();
    private NonFruitBearing nonFruitBearing = new NonFruitBearing();

    @Data
    public static class FruitBearing {
        private BigDecimal basePrice;
    }

    @Data
    public static class NonFruitBearing {
        private BigDecimal basePrice;
    }
}
