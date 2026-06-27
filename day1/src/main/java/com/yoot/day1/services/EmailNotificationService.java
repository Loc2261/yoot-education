package com.yoot.day1.services;

import com.yoot.day1.models.entity.Attendance;
import com.yoot.day1.models.entity.Parent;

public interface EmailNotificationService {
    void sendAbsenceNotification(Parent parent, Attendance attendance);
}
