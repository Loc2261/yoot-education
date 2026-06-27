package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.models.entity.Course;
import com.yoot.day1.services.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER', 'PARENT')")
    public ResponseEntity<ApiResponse<List<Course>>> getCourse() {
        return ResponseEntity.ok(ApiResponse.success(courseService.findAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER', 'PARENT')")
    public ResponseEntity<ApiResponse<Course>> getCourse(@PathVariable Long id) {
        return courseService.findById(id)
                .map(course -> ResponseEntity.ok(ApiResponse.success(course)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Course>> create(@Valid @RequestBody Course course) {
        return ResponseEntity.ok(ApiResponse.success(courseService.save(course)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Course>> update(@PathVariable Long id, @Valid @RequestBody Course course) {
        Course existing = courseService.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found: " + id));
        existing.setCourseCode(course.getCourseCode());
        existing.setName(course.getName());
        existing.setDescription(course.getDescription());
        existing.setTuitionFee(course.getTuitionFee());
        existing.setTotalSessions(course.getTotalSessions());
        existing.setActive(course.isActive());
        return ResponseEntity.ok(ApiResponse.success(courseService.update(existing)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> delete(@PathVariable Long id) {
        if (courseService.findById(id).isEmpty()) {
            throw new NotFoundException("Course not found: " + id);
        }
        courseService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success(id));
    }
}
