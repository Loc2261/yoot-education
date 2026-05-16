package com.yoot.day1.models.entity;
import com.yoot.day1.models.AuditableEntity;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "teachers")
public class Teacher extends AuditableEntity {
    @Column(columnDefinition = "varchar(50) not null")
    private String full_name;

    @Column(columnDefinition = "varchar(50) not null")
    private String email;

    @Column(length = 15)
    private String phone;

    @Column(name = "cccd_image_url")
    private String cccdImageUrl;

    @Column(name = "is_active")
    private boolean isActive;

    @Enumerated(EnumType.STRING)
    @Column(name = "teacher_role")
    private TeacherRole teacherRole;
    public enum TeacherRole {
        TEACHER,ASSISTANT,BOTH
    }

    @Column(name = "teacher_code", unique = true)
    private String teacherCode;
}
