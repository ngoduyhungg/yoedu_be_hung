package com.yo.yoedu_be.dto.student;

import com.yo.yoedu_be.domain.enums.Gender;
import com.yo.yoedu_be.domain.enums.Status;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudentUpsertRequest {
    @NotBlank @Size(max = 20) @Pattern(regexp = "^HV\\d{5}$")
    private String studentCode;
    @NotBlank @Size(max = 100)
    private String fullName;
    private LocalDate dateOfBirth;
    @NotNull
    private Gender gender;
    @Size(min = 1, max = 20)
    private String gradeLevel;
    @Size(max = 100)
    private String schoolName;
    @Size(max = 20)
    private String phone;
    @Min(value = 1)
    private int parentId;
    @NotNull
    private Status status;
    @NotNull @DecimalMin("0.0")
    private BigDecimal latestScore;
    @Size(max = 255)
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}