package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.dto.room.RoomResponse;
import com.yoot.day1.dto.teacher.TeacherResponse;
import com.yoot.day1.models.DiscountType;
import com.yoot.day1.models.entity.Promotion;
import com.yoot.day1.models.entity.ScheduleSlot;
import com.yoot.day1.repositorys.PromotionRepository;
import com.yoot.day1.services.RoomService;
import com.yoot.day1.services.ScheduleSlotService;
import com.yoot.day1.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reference")
public class ReferenceController {
    private final TeacherService teacherService;
    private final RoomService roomService;
    private final ScheduleSlotService scheduleSlotService;
    private final PromotionRepository promotionRepository;

    @GetMapping("/teachers")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<List<TeacherResponse>> teachers() {
        return ApiResponse.success(teacherService.findAll());
    }

    @GetMapping("/rooms")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<List<RoomResponse>> rooms() {
        return ApiResponse.success(roomService.findAll());
    }

    @GetMapping("/schedule-slots")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ApiResponse<List<Map<String, Object>>> scheduleSlots() {
        return ApiResponse.success(scheduleSlotService.findAll().stream().map(this::scheduleSlotResponse).toList());
    }

    @GetMapping("/promotions")
    @PreAuthorize("hasAnyRole('ADMIN', 'CASHIER')")
    public ApiResponse<List<Map<String, Object>>> promotions() {
        return ApiResponse.success(promotionRepository.findAll().stream().map(this::promotionResponse).toList());
    }

    private Map<String, Object> scheduleSlotResponse(ScheduleSlot slot) {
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

    private Map<String, Object> promotionResponse(Promotion promotion) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("id", promotion.getId());
        data.put("code", promotion.getPromoCode());
        data.put("name", promotion.getName());
        data.put("discountType", promotion.getDiscountType() == DiscountType.PERCENT ? "PERCENTAGE" : "FIXED");
        data.put("discountValue", promotion.getDiscountValue());
        data.put("startDate", promotion.getStartDate());
        data.put("endDate", promotion.getEndDate());
        data.put("isActive", promotion.getIsActive());
        data.put("note", promotion.getNote());
        return data;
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
