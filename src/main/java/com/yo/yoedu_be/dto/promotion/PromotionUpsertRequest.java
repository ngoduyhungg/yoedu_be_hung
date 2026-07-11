package com.yo.yoedu_be.dto.promotion;

import com.yo.yoedu_be.domain.enums.DiscountType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PromotionUpsertRequest {

    @NotBlank(message = "Promo code must not be blank")
    @Size(max = 30, message = "Promo code must not exceed 30 characters")
    private String promoCode;

    @NotBlank(message = "Name must not be blank")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @NotNull(message = "Discount type must not be null")
    private DiscountType discountType;

    @NotNull(message = "Discount value must not be null")
    @DecimalMin(value = "0.0", message = "Discount value must be greater than or equal to 0")
    private BigDecimal discountValue;

    @NotNull(message = "Start date must not be null")
    private LocalDate startDate;

    @NotNull(message = "End date must not be null")
    private LocalDate endDate;

    private Boolean isActive = true;

    @Size(max = 255, message = "Note must not exceed 255 characters")
    private String note;
}
