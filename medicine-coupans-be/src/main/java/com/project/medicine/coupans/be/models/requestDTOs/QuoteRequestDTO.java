package com.project.medicine.coupans.be.models.requestDTOs;

import java.util.UUID;

public record QuoteRequestDTO(
        UUID couponId,
        Integer quantity
) { }
