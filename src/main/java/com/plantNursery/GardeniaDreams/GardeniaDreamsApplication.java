package com.plantNursery.GardeniaDreams;

import com.plantNursery.GardeniaDreams.core.pricing.PlantPricingProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(PlantPricingProperties.class)
public class GardeniaDreamsApplication {
	public static void main(String[] args) {
		SpringApplication.run(GardeniaDreamsApplication.class, args);
	}

}
