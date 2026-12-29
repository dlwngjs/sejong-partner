package com.sejong.partner.partner.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Partnership {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partner_id", nullable = false)
    private Partner partner;

    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate verifiedAt;

    private String shortLabel;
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
}
