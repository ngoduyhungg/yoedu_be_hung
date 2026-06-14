package com.yo.yoedu_be.dto.course;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CourseResponse {
    private int id;
    private String sourceCode;
    private String description;
    private BigDecimal tuitionFee = BigDecimal.ZERO;
    private Integer totalSessions = 24;
    private Boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
