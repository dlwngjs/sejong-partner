package com.sejong.partner.partner.entity;

import jakarta.persistence.*;

@Entity
public class Benefit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partnership_id", nullable = false)
    private Partnership partnership;

    private String description;
    private String usageCondition;

    protected Benefit(){}

    public Benefit(Partnership partnership, String description, String usageCondition){
        this.partnership = partnership;
        this.description = description;
        this.usageCondition = usageCondition;
    }
}
