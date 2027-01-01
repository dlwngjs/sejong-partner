package com.sejong.partner.partner.service;


import com.sejong.partner.partner.dto.PartnerSummaryResponse;
import com.sejong.partner.partner.entity.Partnership;
import com.sejong.partner.partner.repository.PartnershipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

        Map<Long, Partnership> byPartner = new LinkedHashMap<>();
        for(Partnership ps : partnerships){
            byPartner.putIfAbsent(ps.getPartner().getId(), ps);
        }

        return byPartner.values().stream().map(PartnerSummaryResponse::from).toList();
    }
}
