package com.project.medicine.coupans.be.services;

import com.project.medicine.coupans.be.models.requestDTOs.PharmacyRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PharmacyService {

    Page<PharmacyResponseDTO> getPharmacies(Pageable pageable);

    PharmacyResponseDTO getPharmacyById(UUID id);

    PharmacyResponseDTO createPharmacy(PharmacyRequestDTO pharmacyRequestDTO);

    PharmacyResponseDTO updatePharmacy(UUID id, PharmacyRequestDTO pharmacyRequestDTO);

    void deletePharmacy(UUID id);

    PharmacyResponseDTO updateDrugs(UUID id, PharmacyRequestDTO pharmacyRequestDTO);
}
