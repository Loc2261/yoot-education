package com.yoot.day1.models.entity;
import com.yoot.day1.models.AuditableEntity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
@Data
@Entity
@Table(name = "teachers")
public class Teacher extends AuditableEntity {
    @Column(name = "full_name", columnDefinition = "varchar(100) not null")
    private String full_name;

    @Column(length = 100)
    private String email;

    @Pattern(regexp = "^(03|05|07|08|09)[0-9]{8}$")
    @Column(length = 20, nullable = false, unique = true)
    private String phone;

    @Column(name = "cccd_image_url")
    private String cccdImageUrl;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "teacher_role", nullable = false)
    private TeacherRole teacherRole = TeacherRole.TEACHER;

    public enum TeacherRole {
        TEACHER, ASSISTANT, BOTH
    }

    @Column(name = "teacher_code", length = 20, nullable = false, unique = true)
    private String teacherCode;
}
