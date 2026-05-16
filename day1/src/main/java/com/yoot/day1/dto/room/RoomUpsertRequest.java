package com.yoot.day1.dto.room;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RoomUpsertRequest {
    @NotBlank
    @Size(max = 100) private String name;
    @Size(max = 20) private String roomCode;

    @Min(1)
    private int capacity;

    @Size(max = 256)
    private String description;
}
