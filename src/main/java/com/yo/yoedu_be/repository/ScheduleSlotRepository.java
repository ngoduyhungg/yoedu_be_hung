package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.ScheduleSlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleSlotRepository extends JpaRepository<ScheduleSlot, Integer> {
    boolean existsBySlotCode(String slotCode);
}
