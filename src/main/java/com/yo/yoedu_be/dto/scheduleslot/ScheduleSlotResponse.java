package com.yo.yoedu_be.dto.scheduleslot;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class ScheduleSlotResponse {
    private int id;
    private String slotCode;
    private Byte weekday;
    private LocalTime startTime;
    private LocalTime endTime;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}