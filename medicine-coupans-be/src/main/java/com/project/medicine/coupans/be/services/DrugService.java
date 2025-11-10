package com.project.medicine.coupans.be.services;

import com.project.medicine.coupans.be.models.requestDTOs.DrugRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.DrugResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface DrugService {

    Page<DrugResponseDTO> getAllDrugs(Pageable pageable);

    DrugResponseDTO getDrugById(UUID id);

    DrugResponseDTO createDrug(DrugRequestDTO drugRequestDTO);

    DrugResponseDTO updateDrug(UUID id, DrugRequestDTO updatedDrugRequestDTO);

    void deleteDrug(UUID id);

    DrugResponseDTO updatePharmacies(UUID id, DrugRequestDTO updatedDrugRequestDTO);
}
