package com.sejong.partner.partner.entity;

import jakarta.persistence.*;

@Entity
public class Benefit {
    // 혜택을 구분하는 번호 (DB가 자동 생성)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 이 혜택이 속한 계약
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "partnership_id", nullable = false)
    private Partnership partnership;

    // 혜택 내용 (예: 10% 할인)
    private String description;
    // 이용 조건 (예: 학생증 제시, 선택)
    private String usageCondition;

    protected Benefit(){}

    public Benefit(Partnership partnership, String description, String usageCondition){
        this.partnership = partnership;
        this.description = description;
        this.usageCondition = usageCondition;
    }

    public Partnership getPartnership() {
        return partnership;
    }

    public String getDescription() {
        return description;
    }

    public String getUsageCondition() {
        return usageCondition;
    }
}
