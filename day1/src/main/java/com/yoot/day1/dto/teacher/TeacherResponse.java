package com.yoot.day1.dto.teacher;

import com.yoot.day1.models.entity.Teacher;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeacherResponse {
    private Long id;
    private String teacherCode;
    private String full_name;
    private String phone;
    private String email;
    private Teacher.TeacherRole teacherRole;
    private String cccdImageUrl;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
