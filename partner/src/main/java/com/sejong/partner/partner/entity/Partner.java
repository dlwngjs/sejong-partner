package com.sejong.partner.partner.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity

public class Partner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String region;
    private String address;
    private String websiteUrl;

    @Enumerated(EnumType.STRING)
    private PartnerType type;

    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;
    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;
}
