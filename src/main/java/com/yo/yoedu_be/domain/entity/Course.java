package com.yo.yoedu_be.domain.entity;

import com.yo.yoedu_be.domain.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
public class Course extends AuditableEntity {
    @Column(name = "source_code", nullable = false, unique = true, length = 20)
    private String sourceCode;
    @Column(length = 500)
    private String description;

    @Column(name = "tuition_fee", nullable = false, precision = 12, scale = 2)
    private BigDecimal tuitionFee = BigDecimal.ZERO;

    @Column(name = "total_sessions", nullable = false)
    private Integer totalSessions = 24;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
