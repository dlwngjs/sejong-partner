package com.sejong.partner.partner.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity

public class Partner {
    // 제휴처를 구분하는 번호 (DB가 자동 생성)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 매장 또는 업체 이름
    private String name;
    // 업종 (음식, 카페, 뷰티 등)
    private String category;
    // 구역 (세종대, 건대, 성수 등, 선택)
    private String region;
    // 주소 (온라인 제휴는 비움)
    private String address;
    // 업체 웹사이트 주소 (선택)
    private String websiteUrl;

    // 오프라인/온라인 구분
    @Enumerated(EnumType.STRING)
    private PartnerType type;

    // 위도: 지도 마커 위치 (온라인은 비움)
    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;
    // 경도: 지도 마커 위치 (온라인은 비움)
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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public PartnerType getType() {
        return type;
    }

    public String getRegion() {
        return region;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public String getAddress() {
        return address;
    }
}
