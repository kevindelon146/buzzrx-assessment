package com.project.medicine.coupans.be.controllers;

import com.project.medicine.coupans.be.models.generic.ApiResponse;
import com.project.medicine.coupans.be.models.requestDTOs.DrugRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.DrugResponseDTO;
import com.project.medicine.coupans.be.services.DrugService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/drugs")
@RequiredArgsConstructor
public class DrugController {

    private final DrugService drugService;

    @GetMapping
    public ResponseEntity<?> getAllDrugs(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        var drugList = drugService.getAllDrugs(pageable);

        if (drugList.isEmpty()) {
            var response = ApiResponse.success(drugList.getContent(), HttpStatus.OK, "No Records Found");
            return ResponseEntity.ok(response);
        }

        var response = ApiResponse.paged(drugList, HttpStatus.OK, "Records fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDrugById(@PathVariable UUID id) {

        var drug = drugService.getDrugById(id);
        var response = ApiResponse.success(drug, HttpStatus.OK, "Record fetched successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DrugResponseDTO>> createDrug(@Valid @RequestBody DrugRequestDTO drugRequestDTO) {

        var createdDrug = drugService.createDrug(drugRequestDTO);
        var response = ApiResponse.success(createdDrug, HttpStatus.CREATED, "Record created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDrug(@PathVariable UUID id, @Valid @RequestBody DrugRequestDTO drugRequestDTO) {

        var updated = drugService.updateDrug(id, drugRequestDTO);
        var response = ApiResponse.success(updated, HttpStatus.OK, "Record updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDrug(@PathVariable UUID id) {

        drugService.deleteDrug(id);
        var response = ApiResponse.success(HttpStatus.NO_CONTENT, "Record deleted successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/pharmacies")
    public ResponseEntity<?> updateDrugPharmacies(@PathVariable UUID id, @RequestBody DrugRequestDTO drugRequestDTO) {

        var updated = drugService.updatePharmacies(id, drugRequestDTO);
        var response = ApiResponse.success(updated, HttpStatus.OK, "Record updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
