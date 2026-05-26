package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.Attendance;
import com.yoot.day1.models.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
