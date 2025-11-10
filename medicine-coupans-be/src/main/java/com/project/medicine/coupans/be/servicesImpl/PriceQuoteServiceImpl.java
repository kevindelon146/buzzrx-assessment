package com.project.medicine.coupans.be.servicesImpl;

import com.project.medicine.coupans.be.entities.Coupon;
import com.project.medicine.coupans.be.enums.DiscountType;
import com.project.medicine.coupans.be.exceptions.CouponValidityException;
import com.project.medicine.coupans.be.exceptions.RecordNotFoundException;
import com.project.medicine.coupans.be.models.requestDTOs.QuoteRequestDTO;
import com.project.medicine.coupans.be.models.requestDTOs.QuoteResponseDTO;
import com.project.medicine.coupans.be.repositories.CouponRepository;
import com.project.medicine.coupans.be.services.PriceQuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PriceQuoteServiceImpl implements PriceQuoteService {

    private final CouponRepository couponRepository;

    private BigDecimal calculatePrice(Coupon coupon, int quantity) {
        BigDecimal discounted;

        if (coupon.getDiscountType() == DiscountType.FLAT) {
            discounted = coupon.getCashPrice().subtract(coupon.getDiscountValue());
        } else {
            discounted = coupon.getCashPrice().multiply(BigDecimal.ONE.subtract(coupon.getDiscountValue().divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
        }

        discounted = discounted.max(coupon.getMinPrice());

        return discounted.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public QuoteResponseDTO getQuote(QuoteRequestDTO quoteDTO) {
        int quantity = quoteDTO.quantity();

        Coupon coupon = couponRepository.findById(quoteDTO.couponId()).orElseThrow(() -> new RecordNotFoundException("No coupon found"));

        LocalDate today = LocalDate.now();
        if (!coupon.isActive()) throw new CouponValidityException("Coupon has been closed");
        if (today.isBefore(coupon.getStartDate()) || today.isAfter(coupon.getEndDate()))
            throw new CouponValidityException("Coupon expired");

        BigDecimal priceBefore = coupon.getCashPrice().multiply(BigDecimal.valueOf(quantity));
        BigDecimal priceAfter = calculatePrice(coupon, quantity);


        return new QuoteResponseDTO(priceBefore, priceAfter);
    }
}
