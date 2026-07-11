package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.ScheduleSlot;
import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotResponse;
import com.yo.yoedu_be.dto.scheduleslot.ScheduleSlotUpsertRequest;
import com.yo.yoedu_be.repository.ScheduleSlotRepository;
import com.yo.yoedu_be.service.ScheduleSlotService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScheduleSlotServiceImpl implements ScheduleSlotService {

    private final ScheduleSlotRepository scheduleSlotRepository;
    private final ModelMapper mapper;

    private ScheduleSlot toEntity(ScheduleSlotUpsertRequest req) {
        return mapper.map(req, ScheduleSlot.class);
    }

    private ScheduleSlotResponse toResponse(ScheduleSlot entity) {
        return mapper.map(entity, ScheduleSlotResponse.class);
    }

    @Override
    public List<ScheduleSlotResponse> findAll() {
        return scheduleSlotRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public Optional<ScheduleSlotResponse> findById(int id) {
        return scheduleSlotRepository.findById(id).map(this::toResponse);
    }

    @Override
    public ScheduleSlotResponse create(ScheduleSlotUpsertRequest req) {
        if (scheduleSlotRepository.existsBySlotCode(req.getSlotCode())) {
            throw new BadRequestException("Slot code already exists");
        }
        ScheduleSlot slot = toEntity(req);
        // Hứng đối tượng trả về từ DB để có đầy đủ ID và thời gian tạo
        ScheduleSlot savedSlot = scheduleSlotRepository.save(slot);
        return toResponse(savedSlot);
    }

    @Override
    public ScheduleSlotResponse update(int id, ScheduleSlotUpsertRequest req) {
        ScheduleSlot slot = scheduleSlotRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule Slot not found with id: " + id));

        // Nếu mã slot code thay đổi, phải kiểm tra xem mã mới có bị trùng không
        if (!slot.getSlotCode().equals(req.getSlotCode()) &&
                scheduleSlotRepository.existsBySlotCode(req.getSlotCode())) {
            throw new BadRequestException("Slot code already exists");
        }

        mapper.map(req, slot);
        ScheduleSlot savedSlot = scheduleSlotRepository.save(slot);
        return toResponse(savedSlot);
    }

    @Override
    public void deleteById(int id) {
        if (!scheduleSlotRepository.existsById(id)) {
            throw new NotFoundException("Schedule Slot not found with id: " + id);
        }
        scheduleSlotRepository.deleteById(id);
    }
}