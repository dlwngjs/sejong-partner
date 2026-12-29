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

    protected Partner(){
    }

    public Partner(String name, String category, String region, String address, String websiteUrl,
                   PartnerType type, BigDecimal latitude, BigDecimal longitude){
        this.name = name;
        this.category = category;
        this.region = region;
        this.address = address;
        this.websiteUrl = websiteUrl;
        this.type = type;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
