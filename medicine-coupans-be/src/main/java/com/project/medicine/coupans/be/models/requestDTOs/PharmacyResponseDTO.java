package com.project.medicine.coupans.be.models.requestDTOs;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record PharmacyResponseDTO(
        UUID id,
        String npi,
        String name,
        String address,
        String city,
        String state,
        String zip,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Set<DrugSummaryDTO> drugs
) {}
