package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "courses")
public class Course extends AuditableEntity {

    @Column(columnDefinition = "varchar(20) not null unique")
    private String CourseCode;

    @Column(columnDefinition = "varchar(50) not null")
    private String name;

    @Column(columnDefinition = "text(255) not null")
    private String description;

    @Column(name = "tuition_fee", precision = 10, scale = 2)
    private java.math.BigDecimal tuitionFee;

    @Column(name = "total_sessions")
    private int totalSessions;

    @Column(name = "is_active")
    private boolean isActive;
}
