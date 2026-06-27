package com.yoot.day1.dto.teacher;

import com.yoot.day1.models.entity.Teacher;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TeacherUpsertRequest(
        @NotBlank @Size(max = 20) String teacherCode,
        @NotBlank @Size(max = 100) String fullName,
        @NotBlank @Size(max = 20) @Pattern(regexp = "^(03|05|07|08|09)[0-9]{8}$") String phone,
        @Email @Size(max = 100) String email,
        @NotNull Teacher.TeacherRole teacherRole,
        @Size(max = 255) String cccdImageUrl,
        boolean active
) {
}
