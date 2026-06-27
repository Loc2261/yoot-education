package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import com.yoot.day1.models.ClassStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "course_classes")
public class CourseClass extends AuditableEntity{
    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "class_code", length = 20, nullable = false, unique = true)
    private String class_code;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @ManyToOne
    @JoinColumn(name = "schedule_slot_id", nullable = false)
    private ScheduleSlot slot;

    @ManyToOne
    @JoinColumn(name = "main_teacher_id", nullable = false)
    private Teacher mainTeacher;

    @ManyToOne
    @JoinColumn(name = "assistant_teacher_id")
    private Teacher assistantTeacher;

    @Column(name = "start_date", nullable = false)
    private LocalDate start_date;

    @Column(name = "end_date")
    private LocalDate end_date;

    @Column(name = "max_students", nullable = false)
    private int max_students;

    @Column(name = "tuition_fee", nullable = false)
    private float tuition_fee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ClassStatus status = ClassStatus.OPEN;
}
