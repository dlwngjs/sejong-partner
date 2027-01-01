package com.sejong.partner.partner.controller;

import com.sejong.partner.partner.dto.PartnerResponse;
import com.sejong.partner.partner.dto.PartnerSummaryResponse;
import com.sejong.partner.partner.service.PartnerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
public class PartnerController {
    private final PartnerService partnerService;

    public PartnerController(PartnerService partnerService){
        this.partnerService = partnerService;
    }

    @GetMapping
    public List<PartnerSummaryResponse> getPartners(){
        return partnerService.findPartners();
    }

    @GetMapping("/{id}")
    public PartnerResponse getPartner(@PathVariable Long id){
        return new PartnerResponse(id, "샘플 국밥", "음식", "세종대");
    }
}
