package com.yoot.day1.models.entity;

import com.yoot.day1.models.AuditableEntity;
import com.yoot.day1.models.UserRole;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class User extends AuditableEntity {
    @Column(nullable = false,unique = true, length = 50)
    private String username;

    @Column(name = "password_hash", columnDefinition = "varchar(255) not null")
    private String passwordHash;

    @Column(name = "full_name", columnDefinition = "varchar(255) not null")
    private String fullName;

    @Column(length = 20)
    private String phone;

    @Column(length = 100)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(length = 20,nullable = false)
    private UserRole role;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Parent parent;;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;;

    @Column(name = "is_active" , nullable = false)
    private boolean  isActive = true;
}
