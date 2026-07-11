package com.yo.yoedu_be.service;

import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotResponse;
import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface ScheduleSlotService {
    List<ScheduleSlotResponse> findAll();
    Optional<ScheduleSlotResponse> findById(int id);
    ScheduleSlotResponse create(ScheduleSlotUpsertRequest req);
    ScheduleSlotResponse update(int id, ScheduleSlotUpsertRequest req);
    void deleteById(int id);
}