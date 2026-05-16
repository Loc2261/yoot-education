package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.models.entity.Parent;

import com.yoot.day1.repositorys.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {
    private final ParentRepository parentRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Parent>>> getParents() {
        return ResponseEntity.ok(ApiResponse.success(parentRepository.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Parent> getById(@PathVariable Long id) {
        return parentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> create(@RequestBody Parent parent) {
        return ResponseEntity.ok(ApiResponse.success(parentRepository.save(parent)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> update(Parent parent) {
        try {
            return ResponseEntity.ok(ApiResponse.success(parentRepository.save(parent)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Parent>> delete(Parent parent) {
        parentRepository.delete(parent);
        return ResponseEntity.ok(ApiResponse.success(parent));
    }
}
