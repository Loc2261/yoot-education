package com.yoot.day1.dto.student;

import com.yoot.day1.models.entity.Student;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record StudentUpsertRequest(
        @NotBlank @Size(max = 20) String studentCode,
        @NotBlank @Size(max = 100) String fullName,
        LocalDate dateOfBirth,
        @NotNull Student.Gender gender,
        @Size(max = 30) String gradeLevel,
        @Size(max = 100) String schoolName,
        @Size(max = 20) String phone,
        Long parentId,
        @NotNull Student.StudentStatus status,
        @NotNull @DecimalMin("0.0") BigDecimal latestScore,
        @Size(max = 255) String note
) {
}
