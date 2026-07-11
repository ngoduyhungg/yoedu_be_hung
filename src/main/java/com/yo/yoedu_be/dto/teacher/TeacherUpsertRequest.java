package com.yo.yoedu_be.dto.teacher;

import com.yo.yoedu_be.domain.enums.TeacherRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TeacherUpsertRequest {
    @NotBlank
    @Size(max = 20)
    private String teacherCode;
    @NotBlank @Size(max = 100)
    private String fullName;
    @NotBlank @Size(max = 20)
    private String phone;
    @Email
    @Size(max = 100)
    private String email;
    @NotNull
    private TeacherRole teacherRole;
    @Size(max = 255)
    private String cccdImageUrl;
    @NotNull
    private Boolean isActive;
}
