package com.yoot.day1.dto.student;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudentResponse {
    private Long id;
    private String full_name;
    private String studentCode;
    private LocalDate dateOfBirth;
    private String gender;
    private String gradeLevel;
    private BigDecimal latestScore;
    private String phone;
    private String schoolName;
    private String note;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
