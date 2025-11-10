package com.project.medicine.coupans.be.repositories;

import com.project.medicine.coupans.be.entities.Drug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DrugRepository extends JpaRepository<Drug, UUID> {
    boolean existsByNdc(String ndc);

    boolean existsByNdcAndIdNot(String ndc, UUID id);
}