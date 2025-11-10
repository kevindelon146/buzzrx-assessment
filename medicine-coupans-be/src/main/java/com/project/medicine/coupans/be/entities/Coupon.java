package com.project.medicine.coupans.be.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.project.medicine.coupans.be.converters.LocalDateTimeAttributeConverter;
import com.project.medicine.coupans.be.enums.DiscountType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(
        name = "coupon",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_coupon_drug_pharmacy_member",
                        columnNames = {"drug_id", "pharmacy_id", "member_id", "group_id", "bin", "pcn", "start_date", "end_date"}
                )
        }
)
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Audited
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "drug_id",nullable = false)
    private UUID drugId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_id",nullable = false, updatable = false, insertable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Drug drug;

    @Column(name = "pharmacy_id",nullable = false)
    private UUID pharmacyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pharmacy_id",nullable = false, updatable = false, insertable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Pharmacy pharmacy;

    @Column(nullable = false)
    private String bin;

    @Column(nullable = false)
    private String pcn;

    @Column(nullable = false)
    private String memberId;

    @Column(nullable = false)
    private String groupId;

    @Column(nullable = false)
    private BigDecimal cashPrice;

    @Enumerated(EnumType.STRING)
    private DiscountType discountType;

    @Column(nullable = false)
    private BigDecimal discountValue;

    @Column(nullable = false)
    private BigDecimal minPrice;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private boolean isActive;

    @Column(name = "created_at", updatable = false)
    @Convert(converter = LocalDateTimeAttributeConverter.class)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @Convert(converter = LocalDateTimeAttributeConverter.class)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
