package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.models.entity.Parent;
import com.yoot.day1.repositorys.ParentRepository;
import jakarta.validation.Valid;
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

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Parent>> create(@Valid @RequestBody Parent parent) {
        return ResponseEntity.ok(ApiResponse.success(parentRepository.save(parent)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Parent>> update(@PathVariable Long id, @Valid @RequestBody Parent parent) {
        Parent existing = parentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Parent not found: " + id));
        existing.setFull_name(parent.getFull_name());
        existing.setAddress(parent.getAddress());
        existing.setEmail(parent.getEmail());
        existing.setPhone(parent.getPhone());
        return ResponseEntity.ok(ApiResponse.success(parentRepository.save(existing)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> delete(@PathVariable Long id) {
        Parent existing = parentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Parent not found: " + id));
        parentRepository.delete(existing);
        return ResponseEntity.ok(ApiResponse.success(id));
    }
}
