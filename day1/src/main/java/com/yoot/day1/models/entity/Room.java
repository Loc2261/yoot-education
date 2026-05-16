package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import com.yoot.day1.models.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rooms")
public class Room extends AuditableEntity {
    @Column(name = "room_code", columnDefinition = "varchar(20) not null unique")
    private String roomCode;
    private int capacity;
    private String description;
    @Column(columnDefinition = "varchar(100) not null")
    private String name;
}
