package com.sejong.partner.config;

import com.sejong.partner.partner.entity.Benefit;
import com.sejong.partner.partner.entity.Partner;
import com.sejong.partner.partner.entity.PartnerType;
import com.sejong.partner.partner.entity.Partnership;
import com.sejong.partner.partner.repository.BenefitRepository;
import com.sejong.partner.partner.repository.PartnerRepository;
import com.sejong.partner.partner.repository.PartnershipRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DummyDataLoader implements CommandLineRunner {
    // 제휴처 저장, 개수 확인
    private final PartnerRepository partnerRepository;
    // 계약 저장
    private final PartnershipRepository partnershipRepository;
    // 혜택 저장
    private final BenefitRepository benefitRepository;

    public DummyDataLoader(PartnerRepository partnerRepository,
                           PartnershipRepository partnershipRepository,
                           BenefitRepository benefitRepository){
        this.partnerRepository = partnerRepository;
        this.partnershipRepository = partnershipRepository;
        this.benefitRepository = benefitRepository;
    }

    @Override
    @Transactional
    public void run(String... args){
        if(partnerRepository.count() > 0){
            return;
        }
        for(int i=1; i<=100; i++){
            Partner partner = partnerRepository.save(new Partner("깍둑"+i, "음식", "세종대",
                    null, null, PartnerType.OFFLINE, new BigDecimal("37.5502"),
                    new BigDecimal("127.0731")));

            Partnership partnership = partnershipRepository.save(new Partnership(partner,
                    LocalDate.of(2026,9,1), LocalDate.of(2027,8,31),
                    LocalDate.of(2026,12,27), "10%", null));

            benefitRepository.save(new Benefit(partnership, "10% 할인", "학생증 제시"));
        }
    }
}
