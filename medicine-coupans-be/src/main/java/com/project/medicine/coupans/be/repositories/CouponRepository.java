package com.project.medicine.coupans.be.repositories;

import com.project.medicine.coupans.be.entities.Coupon;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, UUID>, JpaSpecificationExecutor<Coupon> {
    boolean existsByDrugIdAndPharmacyIdAndMemberIdAndGroupIdAndBinAndPcnAndStartDateAndEndDate(UUID drugId, UUID pharmacyId, String memberId, String groupId, String bin, String pcn, LocalDate startDate, LocalDate endDate);

    boolean existsByDrugIdAndPharmacyIdAndMemberIdAndGroupIdAndBinAndPcnAndStartDateAndEndDateAndIdNot(UUID drugId, UUID pharmacyId, String memberId, String groupId, String bin, String pcn, LocalDate startDate, LocalDate endDate, UUID id);

    @Query("""
    SELECT c FROM Coupon c
    WHERE (:drugId IS NULL OR c.drugId = :drugId)
      AND (:pharmacyId IS NULL OR c.pharmacyId = :pharmacyId)
      AND (:memberId IS NULL OR c.memberId = :memberId)
      AND (:groupId IS NULL OR c.groupId = :groupId)
      AND (:date IS NULL OR :date BETWEEN c.startDate AND c.endDate)
""")
    Page<Coupon> searchCoupons(
            @Param("drugId") UUID drugId,
            @Param("pharmacyId") UUID pharmacyId,
            @Param("memberId") String memberId,
            @Param("groupId") String groupId,
            @Param("date") LocalDate date,
            Pageable pageable
    );


}