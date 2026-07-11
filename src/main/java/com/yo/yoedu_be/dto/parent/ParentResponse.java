package com.yo.yoedu_be.dto.parent;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ParentResponse {
    private int id;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
