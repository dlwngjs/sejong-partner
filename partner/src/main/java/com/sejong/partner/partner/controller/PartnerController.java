package com.sejong.partner.partner.controller;

import com.sejong.partner.partner.dto.PartnerResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partners")

public class PartnerController {
    @GetMapping("/{id}")
    public PartnerResponse getPartner(@PathVariable Long id){
        return new PartnerResponse(id, "샘플 국밥", "음식", "세종대");
    }
}
