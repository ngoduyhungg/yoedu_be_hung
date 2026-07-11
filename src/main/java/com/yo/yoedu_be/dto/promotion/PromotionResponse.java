package com.yo.yoedu_be.dto.promotion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PromotionResponse(
        Integer id,
        String promoCode,
        String name,
        String discountType,
        BigDecimal discountValue,
        LocalDate startDate,
        LocalDate endDate,
        Boolean isActive,
        String note,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
