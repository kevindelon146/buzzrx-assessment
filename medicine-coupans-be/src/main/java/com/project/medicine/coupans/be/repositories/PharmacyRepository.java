package com.project.medicine.coupans.be.repositories;

import com.project.medicine.coupans.be.entities.Pharmacy;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PharmacyRepository extends JpaRepository<Pharmacy, UUID> {
    boolean existsByNpi(@NotBlank(message = "NPI (National Provider Identifier) is required.") String npi);

    boolean existsByNpiAndIdNot(@NotBlank(message = "NPI (National Provider Identifier) is required.") String npi, UUID id);
}