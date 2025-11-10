package com.project.medicine.coupans.be.models.requestDTOs;

import com.project.medicine.coupans.be.enums.DiscountType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record CouponResponseDTO(

        UUID id, DrugSummaryDTO drugDetails, PharmacySummaryDTO pharmacyDetails, String bin, String pcn,
        String memberId, String groupId, BigDecimal cashPrice, DiscountType discountType, BigDecimal discountValue,
        BigDecimal minPrice, LocalDate startDate, LocalDate endDate, boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
