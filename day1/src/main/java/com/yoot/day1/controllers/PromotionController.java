package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.models.DiscountType;
import com.yoot.day1.models.entity.Promotion;
import com.yoot.day1.repositorys.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/promotions")
public class PromotionController {
    private final PromotionRepository promotionRepository;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'CASHIER')")
    public ApiResponse<List<Map<String, Object>>> findAll() {
        return ApiResponse.success(promotionRepository.findAll().stream().map(this::toResponse).toList());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'CASHIER')")
    public ApiResponse<Map<String, Object>> findById(@PathVariable Long id) {
        return ApiResponse.success(toResponse(findPromotion(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Map<String, Object>> create(@RequestBody Map<String, Object> request) {
        return ApiResponse.success("Promotion created", toResponse(promotionRepository.save(toEntity(new Promotion(), request))));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Map<String, Object>> update(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        return ApiResponse.success("Promotion updated", toResponse(promotionRepository.save(toEntity(findPromotion(id), request))));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Long> delete(@PathVariable Long id) {
        promotionRepository.deleteById(id);
        return ApiResponse.success("Promotion deleted", id);
    }

    private Promotion findPromotion(Long id) {
        return promotionRepository.findById(id).orElseThrow(() -> new NotFoundException("Promotion not found: " + id));
    }

    private Promotion toEntity(Promotion promotion, Map<String, Object> request) {
        promotion.setPromoCode(text(request.get("code"), text(request.get("promoCode"), promotion.getPromoCode())));
        promotion.setName(text(request.get("name"), promotion.getName()));
        promotion.setDiscountType(toDiscountType(text(request.get("discountType"), promotion.getDiscountType() == null ? "PERCENT" : promotion.getDiscountType().name())));
        promotion.setDiscountValue(Float.parseFloat(text(request.get("discountValue"), String.valueOf(promotion.getDiscountValue()))));
        promotion.setStartDate(LocalDate.parse(text(request.get("startDate"), promotion.getStartDate() == null ? LocalDate.now().toString() : promotion.getStartDate().toString())));
        promotion.setEndDate(LocalDate.parse(text(request.get("endDate"), promotion.getEndDate() == null ? LocalDate.now().plusMonths(1).toString() : promotion.getEndDate().toString())));
        promotion.setIsActive(Boolean.parseBoolean(text(request.get("isActive"), String.valueOf(promotion.getIsActive()))));
        promotion.setNote(text(request.get("note"), promotion.getNote()));
        return promotion;
    }

    private DiscountType toDiscountType(String value) {
        return switch (value) {
            case "PERCENTAGE", "PERCENT" -> DiscountType.PERCENT;
            default -> DiscountType.AMOUNT;
        };
    }

    private Map<String, Object> toResponse(Promotion promotion) {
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

    private String text(Object value, String fallback) {
        if (value == null || value.toString().isBlank()) {
            return fallback;
        }
        return value.toString();
    }
}
