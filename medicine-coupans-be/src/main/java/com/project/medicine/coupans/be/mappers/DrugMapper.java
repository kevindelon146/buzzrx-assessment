package com.project.medicine.coupans.be.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.medicine.coupans.be.entities.Drug;
import com.project.medicine.coupans.be.models.requestDTOs.DrugRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.DrugResponseDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacySummaryDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DrugMapper {

    private final ObjectMapper objectMapper;

    public Drug toEntity(DrugRequestDTO dto) {
        Drug drug = objectMapper.convertValue(dto, Drug.class);
        drug.setId(null);
        drug.setCreatedAt(null);
        drug.setUpdatedAt(null);

        return drug;
    }

    public DrugResponseDTO toDTO(Drug entity) {
        Set<PharmacySummaryDTO> pharmacies = (entity.getPharmacies() != null && !entity.getPharmacies().isEmpty())
                ? entity.getPharmacies().stream()
                .map(p -> new PharmacySummaryDTO(p.getId(), p.getName()))
                .collect(Collectors.toSet())
                : Set.of();

        return new DrugResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getNdc(),
                entity.getStrength(),
                entity.getForm(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                pharmacies
        );
    }
}
