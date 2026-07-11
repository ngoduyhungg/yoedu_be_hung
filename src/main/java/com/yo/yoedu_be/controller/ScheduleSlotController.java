package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotResponse;
import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotUpsertRequest;
import com.yo.yoedu_be.service.ScheduleSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule-slots")
@RequiredArgsConstructor
public class ScheduleSlotController {

    private final ScheduleSlotService scheduleSlotService;

    @GetMapping
    public ApiResponse<List<ScheduleSlotResponse>> findAll() {
        return ApiResponse.success(scheduleSlotService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ScheduleSlotResponse> findById(@PathVariable int id) {
        ScheduleSlotResponse response = scheduleSlotService.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule Slot not found with id: " + id));
        return ApiResponse.success(response);
    }

    @PostMapping
    public ApiResponse<ScheduleSlotResponse> create(@Valid @RequestBody ScheduleSlotUpsertRequest request) {
        return ApiResponse.success(scheduleSlotService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<ScheduleSlotResponse> update(@PathVariable int id, @Valid @RequestBody ScheduleSlotUpsertRequest request) {
        return ApiResponse.success(scheduleSlotService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        scheduleSlotService.deleteById(id);
        return ApiResponse.successMessage("Deleted schedule slot successfully");
    }
}