package com.sejong.partner.partner.service;


import com.sejong.partner.partner.dto.PartnerSummaryResponse;
import com.sejong.partner.partner.entity.Partnership;
import com.sejong.partner.partner.repository.PartnershipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PartnerService {

    private final PartnershipRepository partnershipRepository;

    public PartnerService(PartnershipRepository partnershipRepository){
        this.partnershipRepository = partnershipRepository;
    }

    public List<PartnerSummaryResponse> findPartners(){
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Seoul"));
        List<Partnership> partnerships = partnershipRepository.findActive(today);
        return partnerships.stream().map(PartnerSummaryResponse::from).toList();
    }
}
