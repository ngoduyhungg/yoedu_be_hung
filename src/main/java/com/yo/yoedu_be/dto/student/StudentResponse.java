package com.yo.yoedu_be.dto.student;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record StudentResponse(
        Integer id,
        String studentCode,
        String fullName,
        LocalDate dateOfBirth,
        String gender,
        String gradeLevel,
        String schoolName,
        String phone,
        Integer parentId,
        String parentName,
        String status,
        BigDecimal latestScore,
        String note,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
