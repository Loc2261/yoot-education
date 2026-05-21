package com.yoot.day1.dto.CourseClass;

import com.yoot.day1.models.ClassStatus;
import java.time.LocalDateTime;

public record CourseClassResponse(
        Long id,
        String classCode,
        String name,
        String courseName,
        String roomName,
        String slotName,
        String mainTeacherName,
        String assistantTeacherName,

        LocalDateTime startDate,
        LocalDateTime endDate,
        int maxStudents,
        double tuitionFee,
        ClassStatus status
) {
}