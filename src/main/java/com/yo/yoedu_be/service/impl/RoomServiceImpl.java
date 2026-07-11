package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Room;
import com.yo.yoedu_be.dto.room.RoomResponse;
import com.yo.yoedu_be.dto.room.RoomUpsertRequest;
import com.yo.yoedu_be.repository.RoomRepository;
import com.yo.yoedu_be.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final ModelMapper mapper;

    @Override
    public List<RoomResponse> findAll() {
        return roomRepository.findAll()
                .stream()
                .map(room -> mapper.map(room, RoomResponse.class))
                .toList();
    }

    @Override
    public RoomResponse findById(int id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with id: " + id));
        return mapper.map(room, RoomResponse.class);
    }

    @Override
    public RoomResponse create(RoomUpsertRequest req) {
        if (roomRepository.existsByRoomCode(req.getRoomCode())) {
            throw new BadRequestException("Room code already exists");
        }
        Room room = mapper.map(req, Room.class);
        Room savedRoom = roomRepository.save(room);
        return mapper.map(savedRoom, RoomResponse.class);
    }

    @Override
    public RoomResponse update(int id, RoomUpsertRequest req) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with id: " + id));

        // Cập nhật thông tin từ request vào thực thể
        mapper.map(req, room);
        Room savedRoom = roomRepository.save(room);
        return mapper.map(savedRoom, RoomResponse.class);
    }

    @Override
    public void deleteById(int id) {
        if (!roomRepository.existsById(id)) {
            throw new NotFoundException("Room not found with id: " + id);
        }
        roomRepository.deleteById(id);
    }
}