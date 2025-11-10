package com.project.medicine.coupans.be.models.requestDTOs;

import java.math.BigDecimal;

public record QuoteResponseDTO(BigDecimal priceBefore, BigDecimal priceAfter) {
}
