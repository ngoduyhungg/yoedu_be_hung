package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.room.RoomResponse;
import com.yo.yoedu_be.dto.room.RoomUpsertRequest;
import com.yo.yoedu_be.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms") // Nhớ chỉnh lại path trên Postman cho khớp nhé
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public ApiResponse<List<RoomResponse>> findAll() {
        return ApiResponse.success(roomService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<RoomResponse> findById(@PathVariable int id) {
        return ApiResponse.success(roomService.findById(id));
    }

    @PostMapping
    public ApiResponse<RoomResponse> create(@Valid @RequestBody RoomUpsertRequest request) {
        return ApiResponse.success(roomService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<RoomResponse> update(@PathVariable int id, @Valid @RequestBody RoomUpsertRequest request) {
        return ApiResponse.success(roomService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        roomService.deleteById(id);
        return ApiResponse.successMessage("Deleted room successfully");
    }
}