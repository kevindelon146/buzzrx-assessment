package com.project.medicine.coupans.be.models.requestDTOs;

import com.project.medicine.coupans.be.enums.DiscountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CouponRequestDTO(

        @NotNull(message = "Drug ID is required") UUID drugId,

        @NotNull(message = "Pharmacy ID is required") UUID pharmacyId,

        @NotBlank(message = "BIN is required") String bin,

        @NotBlank(message = "PCN is required") String pcn,

        @NotBlank(message = "Member ID is required") String memberId,

        @NotBlank(message = "Group ID is required") String groupId,

        @NotNull(message = "Cash price is required") BigDecimal cashPrice,

        @NotNull(message = "Discount type is required") DiscountType discountType, // FLAT or PERCENT

        @NotNull(message = "Discount value is required") BigDecimal discountValue,

        @NotNull(message = "Minimum price is required") BigDecimal minPrice,

        @NotNull(message = "Start date is required") LocalDate startDate,

        @NotNull(message = "End date is required") LocalDate endDate,

        boolean isActive) {
}
