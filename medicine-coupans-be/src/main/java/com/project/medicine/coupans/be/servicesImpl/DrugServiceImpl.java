package com.project.medicine.coupans.be.servicesImpl;

import com.project.medicine.coupans.be.entities.Drug;
import com.project.medicine.coupans.be.entities.Pharmacy;
import com.project.medicine.coupans.be.exceptions.RecordAlreadyExistsException;
import com.project.medicine.coupans.be.exceptions.RecordNotFoundException;
import com.project.medicine.coupans.be.mappers.DrugMapper;
import com.project.medicine.coupans.be.models.requestDTOs.DrugRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.DrugResponseDTO;
import com.project.medicine.coupans.be.repositories.DrugRepository;
import com.project.medicine.coupans.be.repositories.PharmacyRepository;
import com.project.medicine.coupans.be.services.DrugService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Exception.class)
@Slf4j
public class DrugServiceImpl implements DrugService {

    private final DrugRepository drugRepository;
    private final DrugMapper drugMapper;
    private final PharmacyRepository pharmacyRepository;

    @Override
    public Page<DrugResponseDTO> getAllDrugs(Pageable pageable) {
        Page<Drug> drugList = drugRepository.findAll(pageable);

        return drugList.map(drugMapper::toDTO);
    }

    @Override
    public DrugResponseDTO getDrugById(UUID id) {
        Drug drug = drugRepository.findById(id).orElse(null);
        if (drug != null) {
            return drugMapper.toDTO(drug);
        } else throw new RecordNotFoundException("No Record Found");
    }

    @Override
    public DrugResponseDTO createDrug(DrugRequestDTO drugRequestDTO) {
        if (drugRepository.existsByNdc(drugRequestDTO.ndc())) {
            throw new RecordAlreadyExistsException("Drug with NDC " + drugRequestDTO.ndc() + " already exists.");
        }
        Drug drug = drugMapper.toEntity(drugRequestDTO);
        drug = drugRepository.save(drug);

        if (drugRequestDTO.pharmacyIds() != null && !drugRequestDTO.pharmacyIds().isEmpty()) {

            Set<UUID> requestedIds = drugRequestDTO.pharmacyIds();

            Set<Pharmacy> foundPharmacies = validatePharmacyIds(requestedIds);

            if (!foundPharmacies.isEmpty()) {
                drug.setPharmacies(new HashSet<>(foundPharmacies));

                Drug finalDrug = drug;
                foundPharmacies.forEach(pharmacy -> {
                    pharmacy.getDrugs().add(finalDrug);
                    finalDrug.getPharmacies().add(pharmacy);
                    finalDrug.setUpdatedAt(LocalDateTime.now());      // update drug timestamp
                    pharmacy.setUpdatedAt(LocalDateTime.now());      // update pharmacy timestamp
                });

                pharmacyRepository.saveAll(foundPharmacies);
            }
        }
        return drugMapper.toDTO(drug);
    }

    @Override
    public DrugResponseDTO updateDrug(UUID id, DrugRequestDTO drugRequestDTO) {
        Drug existingDrug = drugRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        if (drugRepository.existsByNdcAndIdNot(drugRequestDTO.ndc(), id)) {
            throw new RecordAlreadyExistsException("Another drug with NDC " + drugRequestDTO.ndc() + " already exists.");
        }

        existingDrug.setName(drugRequestDTO.name());
        existingDrug.setNdc(drugRequestDTO.ndc());
        existingDrug.setStrength(drugRequestDTO.strength());
        existingDrug.setForm(drugRequestDTO.form());
        existingDrug.setUpdatedAt(LocalDateTime.now());

        if (drugRequestDTO.pharmacyIds() != null) {
            Set<UUID> pharmacyIds = drugRequestDTO.pharmacyIds();
            Set<Pharmacy> validPharmacies = validatePharmacyIds(pharmacyIds);

            existingDrug.getPharmacies().forEach(pharmacy -> pharmacy.getDrugs().remove(existingDrug));
            existingDrug.getPharmacies().clear();
            existingDrug.getPharmacies().addAll(validPharmacies);

            validPharmacies.forEach(pharmacy -> {
                pharmacy.getDrugs().add(existingDrug);
                existingDrug.getPharmacies().add(pharmacy);
                pharmacy.setUpdatedAt(LocalDateTime.now());      // update pharmacy timestamp
            });

            pharmacyRepository.saveAll(validPharmacies);
        } else {
            existingDrug.getPharmacies().forEach(pharmacy -> pharmacy.getDrugs().remove(existingDrug));
            existingDrug.getPharmacies().clear();
        }
        drugRepository.save(existingDrug);

        return drugMapper.toDTO(existingDrug);
    }

    @Override
    public void deleteDrug(UUID id) {
        Drug drug = drugRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        if (drug.getPharmacies() != null && !drug.getPharmacies().isEmpty()) {
            drug.getPharmacies().forEach(pharmacy -> pharmacy.getDrugs().remove(drug));
            drug.getPharmacies().clear();
        }
        drugRepository.delete(drug);
    }

    @Override
    public DrugResponseDTO updatePharmacies(UUID id, DrugRequestDTO updatedDrugRequestDTO) {
        Drug existingDrug = drugRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        existingDrug.getPharmacies().forEach(pharmacy -> {
            pharmacy.getDrugs().remove(existingDrug);
            pharmacy.setUpdatedAt(LocalDateTime.now());      // update pharmacy timestamp
        });

        if (updatedDrugRequestDTO.pharmacyIds() != null && !updatedDrugRequestDTO.pharmacyIds().isEmpty()) {
            Set<Pharmacy> validPharmacies = validatePharmacyIds(updatedDrugRequestDTO.pharmacyIds());

            existingDrug.getPharmacies().clear();
            existingDrug.getPharmacies().addAll(validPharmacies);
            existingDrug.setUpdatedAt(LocalDateTime.now());

            validPharmacies.forEach(pharmacy -> pharmacy.getDrugs().add(existingDrug));

            pharmacyRepository.saveAll(validPharmacies);
        } else {
            existingDrug.getPharmacies().clear();
            existingDrug.setUpdatedAt(LocalDateTime.now());
            drugRepository.save(existingDrug);
        }
        return drugMapper.toDTO(existingDrug);
    }

    private Set<Pharmacy> validatePharmacyIds(Set<UUID> pharmacyIds) {
        List<Pharmacy> foundPharmacies = pharmacyRepository.findAllById(pharmacyIds);

        if (foundPharmacies.size() != pharmacyIds.size()) {
            Set<UUID> foundIds = foundPharmacies.stream().map(Pharmacy::getId).collect(Collectors.toSet());

            Set<UUID> missingIds = pharmacyIds.stream().filter(idVal -> !foundIds.contains(idVal)).collect(Collectors.toSet());

            log.error("Invalid pharmacy IDs: {}", missingIds);
            throw new IllegalArgumentException("Invalid pharmacies selected");
        }

        return new HashSet<>(foundPharmacies);
    }
}
