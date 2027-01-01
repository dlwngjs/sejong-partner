package com.sejong.partner.partner.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Partnership {
    // 계약을 구분하는 번호 (DB가 자동 생성)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 이 계약을 맺은 제휴처
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private Partner partner;

    // 제휴 시작일
    private LocalDate startDate;
    // 제휴 종료일 (당일까지 유효)
    private LocalDate endDate;
    // 정보를 마지막으로 확인한 날짜
    private LocalDate verifiedAt;

    // 지도 마커에 표시할 짧은 혜택 (예: 10%)
    private String shortLabel;
    // 원본 공지 게시물 링크
    private String sourceUrl;

    protected Partnership(){
    }

    public Partnership(Partner partner, LocalDate startDate, LocalDate endDate, LocalDate verifiedAt,
                       String shortLabel, String sourceUrl){
        this.partner = partner;
        this.startDate = startDate;
        this.endDate = endDate;
        this.verifiedAt = verifiedAt;
        this.shortLabel = shortLabel;
        this.sourceUrl = sourceUrl;
    }

    public Partner getPartner() {
        return partner;
    }

    public String getShortLabel() {
        return shortLabel;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDate getVerifiedAt() {
        return verifiedAt;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }
}
