package com.project.medicine.coupans.be.models.requestDTOs;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;
import java.util.UUID;

/**
 * Request DTO for creating or updating a Drug entity.
 */
public record DrugRequestDTO(

        @NotBlank(message = "Drug name is required and cannot be blank.") String name,

        @NotBlank(message = "NDC (National Drug Code) is required and cannot be blank.") String ndc,

        @NotBlank(message = "Strength is required (e.g., '20 mg').") String strength,

        @NotBlank(message = "Form is required (e.g., 'tablet').") String form,

        Set<UUID> pharmacyIds) {
}
