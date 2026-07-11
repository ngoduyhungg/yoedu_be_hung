package com.yo.yoedu_be.dto.scheduleslot;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;

@Data
public class ScheduleSlotUpsertRequest {
    @NotBlank(message = "Slot code must not be blank")
    private String slotCode;

    @NotNull(message = "Weekday must not be null")
    @Min(value = 1, message = "Weekday must be at least 1 (e.g., 1 = Monday)")
    @Max(value = 7, message = "Weekday must be at most 7 (e.g., 7 = Sunday)")
    private Byte weekday;

    @NotNull(message = "Start time must not be null")
    private LocalTime startTime;

    @NotNull(message = "End time must not be null")
    private LocalTime endTime;

    private String note;
}