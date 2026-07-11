package com.yo.yoedu_be.dto.room;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomUpsertRequest {
    @NotBlank(message = "Room code must not be blank")
    private String roomCode;

    @NotBlank(message = "Room name must not be blank")
    private String name;

    @NotNull(message = "Capacity must not be null")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

    private String description;
}