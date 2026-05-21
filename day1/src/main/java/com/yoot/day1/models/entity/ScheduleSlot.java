package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "schedule_slots")
public class ScheduleSlot extends AuditableEntity {
    @Column(columnDefinition = "varchar(255) not null")
    private String slot_code;

    private String weekday;
    private String start_time;
    private String end_time;

    @Column(columnDefinition = "varchar(255")
    private String note;

}
