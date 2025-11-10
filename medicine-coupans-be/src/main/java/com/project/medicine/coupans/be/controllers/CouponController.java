package com.project.medicine.coupans.be.controllers;

import com.project.medicine.coupans.be.models.generic.ApiResponse;
import com.project.medicine.coupans.be.models.requestDTOs.CouponRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.CouponResponseDTO;
import com.project.medicine.coupans.be.services.CouponService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @GetMapping
    public ResponseEntity<?> getAllCoupons(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(defaultValue = "name") String sortBy, @RequestParam(defaultValue = "ASC") String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        var couponList = couponService.getCoupons(pageable);

        if (couponList.isEmpty()) {
            var response = ApiResponse.success(couponList.getContent(), HttpStatus.OK, "No Records Found");
            return ResponseEntity.ok(response);
        }

        var response = ApiResponse.paged(couponList, HttpStatus.OK, "Records fetched successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCouponById(@PathVariable UUID id) {

        var coupon = couponService.getCouponById(id);
        var response = ApiResponse.success(coupon, HttpStatus.OK, "Record fetched successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CouponResponseDTO>> createCoupon(@Valid @RequestBody CouponRequestDTO couponRequestDTO) {

        var createdCoupon = couponService.createCoupon(couponRequestDTO);
        var response = ApiResponse.success(createdCoupon, HttpStatus.CREATED, "Record created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCoupon(@PathVariable UUID id, @Valid @RequestBody CouponRequestDTO couponRequestDTO) {

        var updated = couponService.updateCoupon(id, couponRequestDTO);
        var response = ApiResponse.success(updated, HttpStatus.OK, "Record updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCoupon(@PathVariable UUID id) {

        couponService.deleteCoupon(id);
        var response = ApiResponse.success(HttpStatus.NO_CONTENT, "Record deleted successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchCoupons(@RequestParam(required = false) UUID drugId, @RequestParam(required = false) UUID pharmacyId, @RequestParam(required = false) String memberId, @RequestParam(required = false) String groupId, @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(defaultValue = "id") String sortBy, @RequestParam(defaultValue = "ASC") String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("DESC") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        var pageResult = couponService.searchCoupons(drugId, pharmacyId, memberId, groupId, date, pageable);

        if (pageResult.isEmpty()) {
            var response = ApiResponse.success(pageResult.getContent(), HttpStatus.OK, "No Records Found");
            return ResponseEntity.ok(response);
        }

        var response = ApiResponse.paged(pageResult, HttpStatus.OK, "Records fetched successfully");
        return ResponseEntity.ok(response);
    }
}
