package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "students")

public class Student extends AuditableEntity {
    @Column(columnDefinition = "varchar(50) not null")
    private String full_name;

    @Column(name = "student_code", unique = true)
    private String studentCode;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender")
    private Gender gender;

    public enum Gender {
        MALE,
        FEMALE,
        OTHER
    }

    @Column(name = "grade_level")
    private String gradeLevel;

    @Column(name = "latest_score", precision = 5, scale = 2)
    private BigDecimal latestScore = BigDecimal.ZERO;

    @Pattern(regexp = "^(03|05|07|08|09)[0-9]{8}$")
    @Column(length = 15)
    private String phone;

    @Column(name = "school_name")
    private String schoolName;

    @Column(columnDefinition = "TEXT")
    private String note;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    public enum StudentStatus {
        ACTIVE, INACTIVE, DROPPED, PAUSED
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private Parent parent;

}
