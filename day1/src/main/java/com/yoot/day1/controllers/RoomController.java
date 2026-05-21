package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.dto.room.RoomResponse;
import com.yoot.day1.dto.room.RoomUpsertRequest;
import com.yoot.day1.services.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<List<RoomResponse>> findAll() {
        return ApiResponse.success(roomService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<RoomResponse> findById(@PathVariable Long id) {
        return roomService.findById(id)
                .map(ApiResponse::success)
                .orElseGet(() -> ApiResponse.error("Room not found", null));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<RoomResponse> create(@RequestBody RoomUpsertRequest req) {
        return ApiResponse.success("Room created", roomService.save(req));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<RoomResponse> update(@PathVariable Long id, @RequestBody RoomUpsertRequest req) {
        return ApiResponse.success("Room updated", roomService.update(id, req));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<?> delete(@PathVariable Long id) {
        roomService.delete(id);
        return ApiResponse.success("Room deleted", id);
    }
}
