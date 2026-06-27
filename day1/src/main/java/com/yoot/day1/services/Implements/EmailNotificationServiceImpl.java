package com.yoot.day1.services.Implements;

import com.yoot.day1.models.entity.Attendance;
import com.yoot.day1.models.entity.Parent;
import com.yoot.day1.services.EmailNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationServiceImpl implements EmailNotificationService {
    private final JavaMailSender mailSender;

    @Value("${app.mail.enabled:false}")
    private boolean enabled;

    @Value("${app.mail.from:}")
    private String from;

    @Override
    public void sendAbsenceNotification(Parent parent, Attendance attendance) {
        if (!enabled || parent == null || !StringUtils.hasText(parent.getEmail())) {
            return;
        }

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            if (StringUtils.hasText(from)) {
                message.setFrom(from);
            }
            message.setTo(parent.getEmail());
            message.setSubject("Thong bao vang hoc");
            message.setText("Kinh gui phu huynh " + parent.getFull_name() + ",\n\n"
                    + "Hoc vien " + attendance.getStudent().getFull_name()
                    + " vang buoi hoc ngay " + attendance.getAttendanceDate() + ".\n\n"
                    + "Vui long lien he trung tam neu can them thong tin.\n"
                    + "YoEdu");
            mailSender.send(message);
        } catch (RuntimeException ex) {
            // Email is a side effect; database notification creation should still succeed.
            log.warn("Failed to send absence email notification to {}", parent.getEmail(), ex);
        }
    }
}
