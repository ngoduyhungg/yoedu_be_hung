package com.yo.yoedu_be.dto.auth;

public record CurrentUserResponse(
        Integer id,
        String username,
        String fullName,
        String role,
        Integer parentId,
        Integer teacherId
) {
}
