package com.plantNursery.GardeniaDreams.api.response;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record PlantPriceApiResponse(String plantId, BigDecimal currentPrice) {
}
