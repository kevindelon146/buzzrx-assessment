package com.project.medicine.coupans.be.mappers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.medicine.coupans.be.entities.Coupon;
import com.project.medicine.coupans.be.models.requestDTOs.CouponRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.CouponResponseDTO;
import com.project.medicine.coupans.be.models.requestDTOs.DrugSummaryDTO;
import com.project.medicine.coupans.be.models.requestDTOs.PharmacySummaryDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CouponMapper {

    private final ObjectMapper objectMapper;

    public Coupon toEntity(CouponRequestDTO dto) {
        Coupon coupon = objectMapper.convertValue(dto, Coupon.class);
        coupon.setId(null);
        coupon.setCreatedAt(null);
        coupon.setUpdatedAt(null);

        return coupon;
    }

    public CouponResponseDTO toDTO(Coupon entity) {
        DrugSummaryDTO drugSummary = new DrugSummaryDTO(
                entity.getDrug().getId(),
                entity.getDrug().getName()
        );

        PharmacySummaryDTO pharmacySummary = new PharmacySummaryDTO(
                entity.getPharmacy().getId(),
                entity.getPharmacy().getName()
        );

        return new CouponResponseDTO(
                entity.getId(),
                drugSummary,
                pharmacySummary,
                entity.getBin(),
                entity.getPcn(),
                entity.getMemberId(),
                entity.getGroupId(),
                entity.getCashPrice(),
                entity.getDiscountType(),
                entity.getDiscountValue(),
                entity.getMinPrice(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.isActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

}
