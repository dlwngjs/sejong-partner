package com.sejong.partner.partner.repository;

import com.sejong.partner.partner.entity.Partnership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface PartnershipRepository extends JpaRepository<Partnership, Long>{
    @Query("""
        select ps from Partnership ps join fetch ps.partner
            where ps.startDate <= :today and ps.endDate >= :today order by ps.endDate desc
    """)
    List<Partnership> findActive(@Param("today")LocalDate today);

    @Query("""
        select ps from Partnership ps join fetch ps.partner
            where ps.partner.id = :partnerId order by ps.endDate desc
    """)
    List<Partnership> findByPartner(@Param("partnerId") Long partnerId);
}
