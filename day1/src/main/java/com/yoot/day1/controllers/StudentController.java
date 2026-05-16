package com.yoot.day1.controllers;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.dto.student.StudentResponse;
import com.yoot.day1.dto.student.StudentUpsertRequest;
import com.yoot.day1.models.entity.Student;
import com.yoot.day1.repositorys.StudentRepository;
import com.yoot.day1.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentsService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        List<StudentResponse> students = studentsService.findAll();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id) {
        return studentsService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ApiResponse<StudentResponse> create(@Valid @RequestBody StudentUpsertRequest request) {
        return ApiResponse.success("Student created", studentsService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> update(
            @PathVariable Long id,
            @RequestBody StudentUpsertRequest req
    ) {
        return ResponseEntity.ok(studentsService.update(id, req));
    }

    @DeleteMapping(value = "/{id}")
    ResponseEntity<?> delete(@PathVariable Long id) {
        studentsService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(id));
    }
}
