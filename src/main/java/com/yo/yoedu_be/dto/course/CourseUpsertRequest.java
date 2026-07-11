package com.yo.yoedu_be.dto.course;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CourseUpsertRequest {
    @NotBlank @Size(max = 20)
    private String courseCode;
    @NotBlank @Size(max = 100)
    private String name;
    @Size(max = 500)
    private String description;
    @NotNull @DecimalMin("0.0")
    private BigDecimal tuitionFee = BigDecimal.ZERO;
    @NotNull
    private Integer totalSessions = 24;
    private Boolean isActive = true;
}
