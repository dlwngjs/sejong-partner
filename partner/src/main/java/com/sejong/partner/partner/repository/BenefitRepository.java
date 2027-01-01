package com.sejong.partner.partner.repository;

import com.sejong.partner.partner.entity.Benefit;
import com.sejong.partner.partner.entity.Partnership;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BenefitRepository extends JpaRepository<Benefit, Long> {
    List<Benefit> findByPartnershipIn(List<Partnership> partnerships);
}
