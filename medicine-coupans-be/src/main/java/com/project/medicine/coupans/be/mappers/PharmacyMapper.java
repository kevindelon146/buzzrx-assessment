package com.project.medicine.coupans.be.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.medicine.coupans.be.entities.Pharmacy;
import com.project.medicine.coupans.be.models.requestDTOs.DrugSummaryDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PharmacyMapper {

    private final ObjectMapper objectMapper;

    public Pharmacy toEntity(PharmacyRequestDTO dto) {
        Pharmacy pharmacy = objectMapper.convertValue(dto, Pharmacy.class);
        pharmacy.setId(null);
        pharmacy.setCreatedAt(null);
        pharmacy.setUpdatedAt(null);
        return pharmacy;
    }

    public PharmacyResponseDTO toDTO(Pharmacy entity) {
        Set<DrugSummaryDTO> drugs = (entity.getDrugs() != null && !entity.getDrugs().isEmpty()) ? entity.getDrugs().stream().map(d -> new DrugSummaryDTO(d.getId(), d.getName())).collect(Collectors.toSet()) : Set.of();

        return new PharmacyResponseDTO(entity.getId(), entity.getNpi(), entity.getName(), entity.getAddress(), entity.getCity(), entity.getState(), entity.getZip(), entity.getCreatedAt(),entity.getUpdatedAt(), drugs);
    }
}
