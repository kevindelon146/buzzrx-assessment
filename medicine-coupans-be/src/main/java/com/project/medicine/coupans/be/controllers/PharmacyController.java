package com.project.medicine.coupans.be.controllers;

import com.project.medicine.coupans.be.models.generic.ApiResponse;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacyRequestDTO;
import com.project.medicine.coupans.be.services.PharmacyService;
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
@RequestMapping("/api/v1/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyService pharmacyService;

    @GetMapping
    public ResponseEntity<?> getAllPharmacies(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC") String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        var pharmacyList = pharmacyService.getPharmacies(pageable);

        if (pharmacyList.isEmpty()) {
            var response = ApiResponse.success(pharmacyList.getContent(), HttpStatus.OK, "No Records Found");
            return ResponseEntity.ok(response);
        }

        var response = ApiResponse.paged(pharmacyList, HttpStatus.OK, "Records fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPharmacyById(@PathVariable UUID id) {

        var pharmacy = pharmacyService.getPharmacyById(id);
        var response = ApiResponse.success(pharmacy, HttpStatus.OK, "Record fetched successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<?> createPharmacy(@Valid @RequestBody PharmacyRequestDTO pharmacyRequestDTO) {

        var createdPharmacy = pharmacyService.createPharmacy(pharmacyRequestDTO);
        var response = ApiResponse.success(createdPharmacy, HttpStatus.CREATED, "Record created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePharmacy(@PathVariable UUID id, @Valid @RequestBody PharmacyRequestDTO pharmacyRequestDTO) {

        var updated = pharmacyService.updatePharmacy(id, pharmacyRequestDTO);
        var response = ApiResponse.success(updated, HttpStatus.OK, "Record updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePharmacy(@PathVariable UUID id) {

        pharmacyService.deletePharmacy(id);
        var response = ApiResponse.success(HttpStatus.NO_CONTENT, "Record deleted successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/{id}/drugs")
    public ResponseEntity<?> updatePharmacyDrugs(@PathVariable UUID id, @RequestBody PharmacyRequestDTO pharmacyRequestDTO) {

        var updated = pharmacyService.updateDrugs(id, pharmacyRequestDTO);
        var response = ApiResponse.success(updated, HttpStatus.OK, "Record updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
