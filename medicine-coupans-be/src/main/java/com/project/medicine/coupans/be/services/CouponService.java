package com.project.medicine.coupans.be.services;

import com.project.medicine.coupans.be.models.requestDTOs.CouponRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.CouponResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.UUID;

public interface CouponService {

    Page<CouponResponseDTO> getCoupons(Pageable pageable);

    CouponResponseDTO createCoupon(CouponRequestDTO couponRequestDTO);

    CouponResponseDTO updateCoupon(UUID id, CouponRequestDTO couponRequestDTO);

    CouponResponseDTO getCouponById(UUID id);

    void deleteCoupon(UUID id);

    Page<CouponResponseDTO> searchCoupons(UUID drugId, UUID pharmacyId, String memberId, String groupId, LocalDate date, Pageable pageable);
}
