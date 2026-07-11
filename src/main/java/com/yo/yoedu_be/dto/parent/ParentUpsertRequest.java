package com.yo.yoedu_be.dto.parent;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ParentUpsertRequest {
    @NotBlank
    @Size(max = 100)
    private String fullName;
    @NotBlank @Size(max = 20)
    private String phone;
    @Email
    @Size(max = 100)
    private String email;
    @Size(max = 255)
    private String address;
}
