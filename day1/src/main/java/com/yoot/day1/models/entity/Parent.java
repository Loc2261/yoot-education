package com.yoot.day1.models.entity;
import com.yoot.day1.models.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "parents")
public class Parent extends AuditableEntity
{
    @Column(columnDefinition = "varchar(50) not null")
    private String full_name;
    private String address;
    @Column(columnDefinition = "varchar(50) not null")
    private String email;
    @Column(length = 15, unique = true)
    private String phone;
}
