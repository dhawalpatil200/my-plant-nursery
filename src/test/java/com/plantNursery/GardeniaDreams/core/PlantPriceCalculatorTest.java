package com.plantNursery.GardeniaDreams.core;

import com.plantNursery.GardeniaDreams.core.model.Plant;
import com.plantNursery.GardeniaDreams.core.pricing.PlantPricingProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlantPriceCalculatorTest {

    private PlantPriceCalculator plantPriceCalculator;
    private PlantPricingProperties pricingProperties;

    @BeforeEach
    void setUp() {
        pricingProperties = new PlantPricingProperties();
        // Align with application.yaml configuration
        pricingProperties.getFruitBearing().setBasePrice(BigDecimal.valueOf(120));
        pricingProperties.getNonFruitBearing().setBasePrice(BigDecimal.valueOf(100));
        plantPriceCalculator = new PlantPriceCalculator(pricingProperties);
    }

    @Test
    void calculate_shouldReturnBasePrice_forFruitBearingWithZeroAge() {
        Plant plant = Plant.builder()
                .id("1")
                .name("Oak")
                .ageInDays(0)
                .lastWateredDate(new Date())
                .wateringIntervalInDays(7)
                .isFruitBearing(true)
                .build();

        BigDecimal expectedPrice = pricingProperties.getFruitBearing().getBasePrice().setScale(2);
        BigDecimal price = plantPriceCalculator.calculate(plant);
        assertEquals(expectedPrice, price);
    }

    @Test
    void calculate_shouldReturn120_forFruitBearingWithOneYear() {
        Plant plant = Plant.builder()
                .id("1")
                .name("Mango")
                .ageInDays(365)
                .lastWateredDate(new Date())
                .wateringIntervalInDays(7)
                .isFruitBearing(true)
                .build();

        BigDecimal basePrice = pricingProperties.getFruitBearing().getBasePrice();
        BigDecimal expectedPrice = basePrice
                .multiply(new BigDecimal("1.20"))
                .setScale(2);
        BigDecimal price = plantPriceCalculator.calculate(plant);
        assertEquals(expectedPrice, price);
    }

    @Test
    void calculate_shouldReturn110_forNonFruitBearingWithOneYear() {
        Plant plant = Plant.builder()
                .id("1")
                .name("Oak")
                .ageInDays(365)
                .lastWateredDate(new Date())
                .wateringIntervalInDays(2)
                .isFruitBearing(false)
                .build();

        BigDecimal basePrice = pricingProperties.getNonFruitBearing().getBasePrice();
        BigDecimal expectedPrice = basePrice
                .multiply(new BigDecimal("1.10"))
                .setScale(2);
        BigDecimal price = plantPriceCalculator.calculate(plant);
        assertEquals(expectedPrice, price);
    }

    @Test
    void calculate_shouldApplyDiscount_forNonFruitBearingOlderThanTenYears() {
        Plant plant = Plant.builder()
                .id("1")
                .name("Oak")
                .ageInDays(11 * 365)
                .lastWateredDate(new Date())
                .wateringIntervalInDays(2)
                .isFruitBearing(false)
                .build();

        BigDecimal basePrice = pricingProperties.getNonFruitBearing().getBasePrice();
        // 11 years: base * (1 + 0.10 * 11) = base * 2.10, then * 0.80 discount
        BigDecimal expectedPrice = basePrice
                .multiply(new BigDecimal("2.10"))
                .multiply(new BigDecimal("0.80"))
                .setScale(2);
        BigDecimal price = plantPriceCalculator.calculate(plant);
        assertEquals(expectedPrice, price);
    }

    @Test
    void calculate_shouldTreatNullAgeAsZero() {
        Plant plant = Plant.builder()
                .id("1")
                .name("Oak")
                .ageInDays(null)
                .lastWateredDate(new Date())
                .wateringIntervalInDays(7)
                .isFruitBearing(true)
                .build();

        BigDecimal expectedPrice = pricingProperties.getFruitBearing().getBasePrice().setScale(2);
        BigDecimal price = plantPriceCalculator.calculate(plant);
        assertEquals(expectedPrice, price);
    }
}
