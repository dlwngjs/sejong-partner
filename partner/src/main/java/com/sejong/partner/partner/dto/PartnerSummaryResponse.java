package com.sejong.partner.partner.dto;

import com.sejong.partner.partner.entity.Partner;
import com.sejong.partner.partner.entity.PartnerType;
import com.sejong.partner.partner.entity.Partnership;

import java.math.BigDecimal;

public record PartnerSummaryResponse(Long id, String name, PartnerType type,
                                     String category, String region, BigDecimal latitude,
                                     BigDecimal longitude, String shortLabel) {
    public static PartnerSummaryResponse from(Partnership partnership){
        Partner partner = partnership.getPartner();
        return new PartnerSummaryResponse(partner.getId(), partner.getName(), partner.getType(),
                partner.getCategory(), partner.getRegion(), partner.getLatitude(),
                partner.getLongitude(), partnership.getShortLabel());
    }
}
