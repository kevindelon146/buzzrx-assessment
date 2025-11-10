package com.project.medicine.coupans.be.models.requestDTOs;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record DrugResponseDTO(
        UUID id,
        String name,
        String ndc,
        String strength,
        String form,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Set<PharmacySummaryDTO> pharmacies
) { }
