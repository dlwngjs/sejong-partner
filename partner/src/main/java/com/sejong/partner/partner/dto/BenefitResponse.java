package com.sejong.partner.partner.dto;

import com.sejong.partner.partner.entity.Benefit;

public record BenefitResponse(String description, String usageCondition) {
    public static BenefitResponse from(Benefit benefit){
        return new BenefitResponse(benefit.getDescription(), benefit.getUsageCondition());
    }
}
