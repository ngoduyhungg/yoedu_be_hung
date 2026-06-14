package com.yo.yoedu_be.dto.student;

import com.yo.yoedu_be.domain.enums.Gender;
import com.yo.yoedu_be.domain.enums.Status;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
public class StudentResponse {
    private int id;
    private String studentCode;
    private String fullName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String schoolName;
    private String phone;
    private String gradeLevel;
    private int parentId;
    private Status status;
    private BigDecimal latestScore;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
