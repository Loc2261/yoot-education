package com.yoot.day1.repositorys;

import com.yoot.day1.models.NotificationRecipientType;
import com.yoot.day1.models.entity.Attendance;
import com.yoot.day1.models.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientTypeAndRecipientRefIdOrderByCreatedAtDesc(NotificationRecipientType recipientType, Long recipientRefId);
}
