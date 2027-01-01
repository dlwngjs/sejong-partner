package com.sejong.partner.partner.dto;

import com.sejong.partner.partner.entity.PartnerType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record PartnerDetailResponse(Long id, String name, PartnerType type,
                                    String category, String region, String address,
                                    BigDecimal latitude, BigDecimal longitude,
                                    String shortLabel, LocalDate startDate, LocalDate endDate,
                                    boolean expired, LocalDate verifiedAt, String sourceUrl,
                                    List<BenefitResponse> benefits) {

}
