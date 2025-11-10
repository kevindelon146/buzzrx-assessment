package com.project.medicine.coupans.be.models.requestDTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;
import java.util.UUID;

public record PharmacyRequestDTO(

        @NotBlank(message = "NPI (National Provider Identifier) is required.")
        String npi,

        @NotBlank(message = "Pharmacy name is required.")
        String name,

        @NotBlank(message = "Address is required.")
        String address,

        @NotBlank(message = "City is required.")
        String city,

        @NotBlank(message = "State is required.")
        @Size(min = 2, max = 2, message = "State must be 2 characters (e.g., 'CA').")
        String state,

        @NotBlank(message = "Zip Code is required.")
        String zip,

        Set<UUID>drugIds
) {}
