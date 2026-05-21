package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.models.entity.Parent;
import com.yoot.day1.repositorys.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {
    private final ParentRepository parentRepository;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ResponseEntity<ApiResponse<List<Parent>>> getParents() {
        return ResponseEntity.ok(ApiResponse.success(parentRepository.findAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ACADEMIC_STAFF', 'CASHIER')")
    public ResponseEntity<Parent> getById(@PathVariable Long id) {
        return parentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Parent>> create(@RequestBody Parent parent) {
        return ResponseEntity.ok(ApiResponse.success(parentRepository.save(parent)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Parent>> update(Parent parent) {
        try {
            return ResponseEntity.ok(ApiResponse.success(parentRepository.save(parent)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Parent>> delete(Parent parent) {
        parentRepository.delete(parent);
        return ResponseEntity.ok(ApiResponse.success(parent));
    }
}
