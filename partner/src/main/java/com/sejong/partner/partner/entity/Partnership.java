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

}
