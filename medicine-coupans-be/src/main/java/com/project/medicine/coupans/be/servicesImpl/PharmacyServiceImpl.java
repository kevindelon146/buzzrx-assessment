package com.project.medicine.coupans.be.servicesImpl;

import com.project.medicine.coupans.be.entities.Drug;
import com.project.medicine.coupans.be.entities.Pharmacy;
import com.project.medicine.coupans.be.exceptions.RecordAlreadyExistsException;
import com.project.medicine.coupans.be.exceptions.RecordNotFoundException;
import com.project.medicine.coupans.be.mappers.PharmacyMapper;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyResponseDTO;
import com.project.medicine.coupans.be.repositories.DrugRepository;
import com.project.medicine.coupans.be.repositories.PharmacyRepository;
import com.project.medicine.coupans.be.services.PharmacyService;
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

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Exception.class)
public class PharmacyServiceImpl implements PharmacyService {

    private final PharmacyRepository pharmacyRepository;
    private final PharmacyMapper pharmacyMapper;
    private final DrugRepository drugRepository;

    @Override
    public Page<PharmacyResponseDTO> getPharmacies(Pageable pageable) {
        Page<Pharmacy> pharmacyList = pharmacyRepository.findAll(pageable);
        return pharmacyList.map(pharmacyMapper::toDTO);
    }

    @Override
    public PharmacyResponseDTO getPharmacyById(UUID id) {
        Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        return pharmacyMapper.toDTO(pharmacy);
    }

    @Override
    public PharmacyResponseDTO createPharmacy(PharmacyRequestDTO pharmacyRequestDTO) {

        if (pharmacyRepository.existsByNpi(pharmacyRequestDTO.npi())) {
            throw new RecordAlreadyExistsException("Pharmacy with NPI " + pharmacyRequestDTO.npi() + " already exists");
        }

        Pharmacy pharmacy = pharmacyMapper.toEntity(pharmacyRequestDTO);
        pharmacyRepository.save(pharmacy);

        if (pharmacyRequestDTO.drugIds() != null && !pharmacyRequestDTO.drugIds().isEmpty()) {

            Set<UUID> requestedDrugIds = pharmacyRequestDTO.drugIds();
            Set<Drug> foundDrugs = validateDrugIds(requestedDrugIds);

            if (!foundDrugs.isEmpty()) {
                pharmacy.setDrugs(foundDrugs);

                foundDrugs.forEach(drug -> {
                    drug.getPharmacies().add(pharmacy);
                    drug.setUpdatedAt(LocalDateTime.now());
                });

                drugRepository.saveAll(foundDrugs);
            }
        }
        return pharmacyMapper.toDTO(pharmacy);
    }

    @Override
    public PharmacyResponseDTO updatePharmacy(UUID id, PharmacyRequestDTO pharmacyRequestDTO) {
        Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        if (pharmacyRepository.existsByNpiAndIdNot(pharmacyRequestDTO.npi(), id)) {
            throw new RecordAlreadyExistsException("Another Pharmacy with NPI: " + pharmacyRequestDTO.npi() + " already exists");
        }

        pharmacy.setName(pharmacyRequestDTO.name());
        pharmacy.setNpi(pharmacyRequestDTO.npi());
        pharmacy.setAddress(pharmacyRequestDTO.address());
        pharmacy.setCity(pharmacyRequestDTO.city());
        pharmacy.setState(pharmacyRequestDTO.state());
        pharmacy.setZip(pharmacyRequestDTO.zip());
        pharmacy.setUpdatedAt(LocalDateTime.now());

        if (pharmacyRequestDTO.drugIds() != null && !pharmacyRequestDTO.drugIds().isEmpty()) {
            Set<UUID> updatedDrugIds = pharmacyRequestDTO.drugIds();
            Set<Drug> foundDrugs = validateDrugIds(updatedDrugIds);

            pharmacy.getDrugs().forEach(drug -> drug.getPharmacies().remove(pharmacy));
            pharmacy.getDrugs().clear();
            pharmacy.getDrugs().addAll(foundDrugs);

            foundDrugs.forEach(drug -> {
                drug.getPharmacies().add(pharmacy);
                drug.setUpdatedAt(LocalDateTime.now()); // update the timestamp
            });

            drugRepository.saveAll(foundDrugs);
        } else {
            pharmacy.getDrugs().forEach(drug -> drug.getPharmacies().remove(pharmacy));
            pharmacy.getDrugs().clear();
        }
        pharmacyRepository.save(pharmacy);

        return pharmacyMapper.toDTO(pharmacy);
    }

    @Override
    public void deletePharmacy(UUID id) {
        Pharmacy pharmacy = pharmacyRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));

        if (pharmacy.getDrugs() != null && !pharmacy.getDrugs().isEmpty()) {
            pharmacy.getDrugs().forEach(drug -> drug.getPharmacies().remove(pharmacy));
            pharmacy.getDrugs().clear();
        }

        pharmacyRepository.delete(pharmacy);
    }

    @Override
    public PharmacyResponseDTO updateDrugs(UUID id, PharmacyRequestDTO pharmacyRequestDTO) {
        Pharmacy existingPharmacy = pharmacyRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("No Record Found"));
        existingPharmacy.getDrugs().forEach(drug -> {
            drug.getPharmacies().remove(existingPharmacy);
            drug.setUpdatedAt(LocalDateTime.now());
        });

        if (pharmacyRequestDTO.drugIds() != null && !pharmacyRequestDTO.drugIds().isEmpty()) {
            Set<UUID> requestedDrugIds = pharmacyRequestDTO.drugIds();
            Set<Drug> foundDrugs = validateDrugIds(requestedDrugIds);

            existingPharmacy.getDrugs().clear();
            existingPharmacy.getDrugs().addAll(foundDrugs);
            existingPharmacy.setUpdatedAt(LocalDateTime.now());

            drugRepository.saveAll(foundDrugs);
        } else {
            existingPharmacy.getDrugs().clear();
            existingPharmacy.setUpdatedAt(LocalDateTime.now());
            pharmacyRepository.save(existingPharmacy);
        }

        return pharmacyMapper.toDTO(existingPharmacy);
    }

    private Set<Drug> validateDrugIds(Set<UUID> drugIds) {
        List<Drug> foundDrugs = drugRepository.findAllById(drugIds);

        if (foundDrugs.size() != drugIds.size()) {
            Set<UUID> foundIds = foundDrugs.stream().map(Drug::getId).collect(Collectors.toSet());

            Set<UUID> missingIds = drugIds.stream().filter(idVal -> !foundIds.contains(idVal)).collect(Collectors.toSet());

            log.error("Invalid drug IDs: {}", missingIds);
            throw new IllegalArgumentException("Invalid drugs selected");
        }
        return new HashSet<>(foundDrugs);
    }
}
