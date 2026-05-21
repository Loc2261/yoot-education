package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import com.yoot.day1.models.ClassStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "course_classes")
public class CourseClass extends AuditableEntity{
    @Column(columnDefinition = "varchar(100)")
    private String name;

    @Column(columnDefinition = "varchar(20)")
    private String class_code;

    @ManyToOne
    @JoinColumn(name = "course_id",columnDefinition = "varchar(20)",nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "room_id",columnDefinition = "varchar(20)",nullable = false)
    private Room room;

    @ManyToOne
    @JoinColumn(name = "schedule_slot_id",columnDefinition = "varchar(20)",nullable = false)
    private ScheduleSlot slot;

    @ManyToOne
    @JoinColumn(name = "main_teacher_id",columnDefinition = "varchar(20)", nullable = false)
    private Teacher mainTeacher;

    @ManyToOne
    @JoinColumn(name = "assistant_teacher_id",columnDefinition = "varchar(20)",nullable = false)
    private Teacher assistantTeacher;

    private LocalDateTime start_date;
    private LocalDateTime end_date;
    private int max_students;

    @Column(columnDefinition = "decimal",precision = 12,scale = 2)
    private double tuition_fee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ClassStatus status = ClassStatus.OPEN;
}
