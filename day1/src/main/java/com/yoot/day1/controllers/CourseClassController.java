package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.dto.CourseClass.CourseClassResponse;
import com.yoot.day1.dto.CourseClass.CourseClassUpsertRequest;
import com.yoot.day1.services.CourseClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course-classes")
public class CourseClassController {
    private final CourseClassService courseClassService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER', 'PARENT')")
    public ApiResponse<List<CourseClassResponse>> findAll() {
        return ApiResponse.success(courseClassService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER', 'PARENT')")
    public ApiResponse<CourseClassResponse> findById(@PathVariable Long id) {
        return courseClassService.findById(id)
                .map(ApiResponse::success)
                .orElseGet(() -> ApiResponse.error("Course class not found", null));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<CourseClassResponse> create(@Valid @RequestBody CourseClassUpsertRequest request) {
        return ApiResponse.success("Course class created", courseClassService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<CourseClassResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseClassUpsertRequest request
    ) {
        return ApiResponse.success("Course class updated", courseClassService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Long> delete(@PathVariable Long id) {
        courseClassService.delete(id);
        return ApiResponse.success("Course class deleted", id);
    }
}
