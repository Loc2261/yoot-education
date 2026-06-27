package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.models.entity.ScheduleSlot;
import com.yoot.day1.services.ScheduleSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/schedule-slots")
public class ScheduleSlotController {
    private final ScheduleSlotService scheduleSlotService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<List<Map<String, Object>>> findAll() {
        return ApiResponse.success(scheduleSlotService.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<Map<String, Object>> findById(@PathVariable Long id) {
        return ApiResponse.success(toResponse(scheduleSlotService.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule slot not found: " + id))));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Map<String, Object>> create(@RequestBody Map<String, Object> request) {
        return ApiResponse.success("Schedule slot created", toResponse(scheduleSlotService.save(toEntity(new ScheduleSlot(), request))));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Map<String, Object>> update(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        ScheduleSlot slot = scheduleSlotService.findById(id)
                .orElseThrow(() -> new NotFoundException("Schedule slot not found: " + id));
        return ApiResponse.success("Schedule slot updated", toResponse(scheduleSlotService.save(toEntity(slot, request))));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Long> delete(@PathVariable Long id) {
        scheduleSlotService.delete(id);
        return ApiResponse.success("Schedule slot deleted", id);
    }

    private ScheduleSlot toEntity(ScheduleSlot slot, Map<String, Object> request) {
        slot.setSlot_code(text(request.get("code"), text(request.get("label"), slot.getSlot_code())));
        slot.setWeekday(toWeekday(text(request.get("weekday"), text(request.get("dayOfWeek"), String.valueOf(slot.getWeekday())))));
        slot.setStart_time(LocalTime.parse(text(request.get("startTime"), text(request.get("start_time"), slot.getStart_time() == null ? "08:00" : slot.getStart_time().toString()))));
        slot.setEnd_time(LocalTime.parse(text(request.get("endTime"), text(request.get("end_time"), slot.getEnd_time() == null ? "09:00" : slot.getEnd_time().toString()))));
        slot.setNote(text(request.get("note"), slot.getNote()));
        return slot;
    }

    private Map<String, Object> toResponse(ScheduleSlot slot) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", slot.getId());
        data.put("code", slot.getSlot_code());
        data.put("label", slot.getSlot_code());
        data.put("weekday", slot.getWeekday());
        data.put("dayOfWeek", weekdayName(slot.getWeekday()));
        data.put("startTime", slot.getStart_time());
        data.put("endTime", slot.getEnd_time());
        data.put("note", slot.getNote());
        return data;
    }

    private String text(Object value, String fallback) {
        if (value == null || value.toString().isBlank()) {
            return fallback;
        }
        return value.toString();
    }

    private byte toWeekday(String value) {
        return switch (value.toUpperCase()) {
            case "MONDAY" -> (byte) 1;
            case "TUESDAY" -> (byte) 2;
            case "WEDNESDAY" -> (byte) 3;
            case "THURSDAY" -> (byte) 4;
            case "FRIDAY" -> (byte) 5;
            case "SATURDAY" -> (byte) 6;
            case "SUNDAY" -> (byte) 7;
            default -> Byte.parseByte(value);
        };
    }

    private String weekdayName(byte value) {
        return switch (value) {
            case 1 -> "MONDAY";
            case 2 -> "TUESDAY";
            case 3 -> "WEDNESDAY";
            case 4 -> "THURSDAY";
            case 5 -> "FRIDAY";
            case 6 -> "SATURDAY";
            case 7 -> "SUNDAY";
            default -> String.valueOf(value);
        };
    }
}
