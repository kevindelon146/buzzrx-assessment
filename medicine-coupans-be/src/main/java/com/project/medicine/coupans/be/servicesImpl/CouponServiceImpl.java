package com.project.medicine.coupans.be.servicesImpl;

import com.project.medicine.coupans.be.entities.Coupon;
import com.project.medicine.coupans.be.entities.Drug;
import com.project.medicine.coupans.be.entities.Pharmacy;
import com.project.medicine.coupans.be.exceptions.RecordAlreadyExistsException;
import com.project.medicine.coupans.be.exceptions.RecordNotFoundException;
import com.project.medicine.coupans.be.mappers.CouponMapper;
import com.project.medicine.coupans.be.models.requestDTOs.CouponRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.CouponResponseDTO;
import com.project.medicine.coupans.be.repositories.CouponRepository;
import com.project.medicine.coupans.be.repositories.DrugRepository;
import com.project.medicine.coupans.be.repositories.PharmacyRepository;
import com.project.medicine.coupans.be.services.CouponService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(rollbackOn = Exception.class)
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    private final DrugRepository drugRepository;
    private final PharmacyRepository pharmacyRepository;
    private final CouponMapper couponMapper;

    @Override
    public Page<CouponResponseDTO> getCoupons(Pageable pageable) {
        Page<Coupon> couponsList = couponRepository.findAll(pageable);

        return couponsList.map(couponMapper::toDTO);
    }

    @Override
    public CouponResponseDTO createCoupon(CouponRequestDTO couponRequestDTO) {

        Drug drug = drugRepository.findById(couponRequestDTO.drugId()).orElseThrow(() -> new RecordNotFoundException("Drug not found"));

        Pharmacy pharmacy = pharmacyRepository.findById(couponRequestDTO.pharmacyId()).orElseThrow(() -> new RecordNotFoundException("Pharmacy not found"));

        if (!pharmacy.getDrugs().contains(drug)) {
            throw new IllegalArgumentException("Pharmacy does not contain this drug");
        }

        boolean exists = couponRepository.existsByDrugIdAndPharmacyIdAndMemberIdAndGroupIdAndBinAndPcnAndStartDateAndEndDate(couponRequestDTO.drugId(), couponRequestDTO.pharmacyId(), couponRequestDTO.memberId(), couponRequestDTO.groupId(), couponRequestDTO.bin(), couponRequestDTO.pcn(), couponRequestDTO.startDate(), couponRequestDTO.endDate());

        if (exists) {
            throw new RecordAlreadyExistsException("A coupon already exists for this drug, pharmacy, and member within the same date range.");
        }

        Coupon coupon = couponMapper.toEntity(couponRequestDTO);
        coupon.setDrug(drug);
        coupon.setPharmacy(pharmacy);
        coupon = couponRepository.save(coupon);

        return couponMapper.toDTO(coupon);
    }

    @Override
    public CouponResponseDTO updateCoupon(UUID id, CouponRequestDTO couponRequestDTO) {

        Coupon existingCoupon = couponRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Record not found"));

        Drug drug;
        Pharmacy pharmacy;
        if (!existingCoupon.getDrugId().equals(couponRequestDTO.drugId())) {
            drug = drugRepository.findById(couponRequestDTO.drugId()).orElseThrow(() -> new RecordNotFoundException("Drug not found"));
        } else {
            drug = existingCoupon.getDrug();
        }

        if (!existingCoupon.getPharmacyId().equals(couponRequestDTO.pharmacyId())) {
            pharmacy = pharmacyRepository.findById(couponRequestDTO.pharmacyId()).orElseThrow(() -> new RecordNotFoundException("Pharmacy not found"));
        } else {
            pharmacy = existingCoupon.getPharmacy();
        }

        if (!pharmacy.getDrugs().contains(drug)) {
            throw new IllegalArgumentException("Pharmacy does not contain this drug");
        }

        boolean exists = couponRepository.existsByDrugIdAndPharmacyIdAndMemberIdAndGroupIdAndBinAndPcnAndStartDateAndEndDateAndIdNot(couponRequestDTO.drugId(), couponRequestDTO.pharmacyId(), couponRequestDTO.memberId(), couponRequestDTO.groupId(), couponRequestDTO.bin(), couponRequestDTO.pcn(), couponRequestDTO.startDate(), couponRequestDTO.endDate(), id);

        if (exists) {
            throw new RecordAlreadyExistsException("Another coupon already exists for this drug, pharmacy, and member within the same date range.");
        }

        Coupon updatedCoupon = couponMapper.toEntity(couponRequestDTO);

        updatedCoupon.setCreatedAt(existingCoupon.getCreatedAt());
        updatedCoupon.setId(id);
        updatedCoupon.setDrug(drug);
        updatedCoupon.setPharmacy(pharmacy);

        couponRepository.save(updatedCoupon);

        return couponMapper.toDTO(updatedCoupon);
    }

    @Override
    public CouponResponseDTO getCouponById(UUID id) {

        Coupon coupon = couponRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Record not found"));

        return couponMapper.toDTO(coupon);
    }

    @Override
    public void deleteCoupon(UUID id) {
        if (couponRepository.existsById(id)) {
            couponRepository.deleteById(id);
        } else throw new RecordNotFoundException("Record not found");
    }

    @Override
    public Page<CouponResponseDTO> searchCoupons(UUID drugId, UUID pharmacyId, String memberId, String groupId, LocalDate date, Pageable pageable) {

        Page<Coupon> result = couponRepository.searchCoupons(drugId, pharmacyId, memberId, groupId, date, pageable);
        return result.map(couponMapper::toDTO);
    }

}
