package com.yo.yoedu_be.dto.teacher;

import com.yo.yoedu_be.domain.enums.TeacherRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeacherResponse {
    private Integer id;
    private String teacherCode;
    private String fullName;
    private String phone;
    private String email;
    private TeacherRole teacherRole;
    private String cccdImageUrl;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
