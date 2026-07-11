package com.yo.yoedu_be.dto.room;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RoomResponse {
    private Integer id;
    private String roomCode;
    private String name;
    private Integer capacity;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}