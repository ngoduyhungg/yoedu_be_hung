package com.yo.yoedu_be.service;

import com.yo.yoedu_be.dto.room.RoomResponse;
import com.yo.yoedu_be.dto.room.RoomUpsertRequest;
import java.util.List;

public interface RoomService {
    List<RoomResponse> findAll();
    RoomResponse findById(int id);
    RoomResponse create(RoomUpsertRequest req);
    RoomResponse update(int id, RoomUpsertRequest req);
    void deleteById(int id);
}