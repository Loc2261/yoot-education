package com.yoot.day1.services.Implements;

import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.attendance.AttendanceCreateRequest;
import com.yoot.day1.dto.attendance.AttendanceResponse;
import com.yoot.day1.dto.auth.AuthResponse;
import com.yoot.day1.models.AttendanceStatus;
import com.yoot.day1.models.NotificationRecipientType;
import com.yoot.day1.models.NotificationType;
import com.yoot.day1.models.entity.*;
import com.yoot.day1.repositorys.*;
import com.yoot.day1.services.AttendanceService;
import com.yoot.day1.services.AuthService;
import com.yoot.day1.services.EmailNotificationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final NotificationRepository notificationRepository;
    private final StudentRepository studentRepository;
    private final CourseClassRepository courseClassRepository;
    private final AuthService authService;
    private final EmailNotificationService emailNotificationService;
    private final ModelMapper mapper;
    @Override
    @Transactional
    public AttendanceResponse create(AttendanceCreateRequest request, String username) throws BadRequestException, NotFoundException {
        CourseClass courseClass = courseClassRepository.findById(request.getCourseClassId())
                .orElseThrow(() -> new NotFoundException("Class not found with id " + request.getCourseClassId()));
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new NotFoundException("Student not found with id " + request.getStudentId()));

        validateAttendanceDate(courseClass, request.getAttendanceDate());

        // enrollmentService.getEnrollment(request.studentId(), request.courseClassId());

        if (attendanceRepository.existsByCourseClassIdAndStudentIdAndAttendanceDate(
                request.getCourseClassId(), request.getStudentId(), request.getAttendanceDate())) {
            throw new BadRequestException(duplicateAttendanceMessage(request));
        }

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setCourseClass(courseClass);
        attendance.setAttendanceDate(request.getAttendanceDate());
        attendance.setStatus(request.getStatus());
        attendance.setNote(request.getNote());
        User recorder = authService.findActiveUserByUsername(username);
        attendance.setRecordedByUser(recorder);
        Attendance saved;
        try {
            saved = attendanceRepository.save(attendance);
        } catch (DataIntegrityViolationException ex) {
            if (attendanceRepository.existsByCourseClassIdAndStudentIdAndAttendanceDate(
                    request.getCourseClassId(), request.getStudentId(), request.getAttendanceDate())) {
                throw new BadRequestException(duplicateAttendanceMessage(request));
            }
            throw ex;
        }

        if (request.getStatus() == AttendanceStatus.ABSENT && saved.getStudent().getParent() != null) {
            Notification notification = new Notification();
            notification.setRecipientType(NotificationRecipientType.PARENT);
            notification.setRecipientRefId(saved.getStudent().getParent().getId());
            notification.setStudent(saved.getStudent());
            notification.setType(NotificationType.ABSENCE);
            notification.setTitle("Thông báo vắng học");
            notification.setContent("Học viên " + saved.getStudent().getFull_name() + " vắng buổi học ngày "
                    + saved.getAttendanceDate() + ".");
            notification.setRelatedEntityType("attendance");
            notification.setRelatedEntityId(saved.getId());
            notificationRepository.save(notification);
            emailNotificationService.sendAbsenceNotification(saved.getStudent().getParent(), saved);
        }
        return toResponse(saved);
    }
    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> findByClassId(Long classId) {
        courseClassRepository.findById(classId)
                .orElseThrow(() -> new NotFoundException("Class not found with id " + classId));
        return attendanceRepository.findByCourseClassId(classId).stream().map(this::toResponse).toList();
    }

    private void validateAttendanceDate(CourseClass courseClass, LocalDate attendanceDate) throws BadRequestException {
        if (attendanceDate.isBefore(courseClass.getStart_date())) {
            throw new BadRequestException("Attendance date must not be before class start date");
        }
        if (courseClass.getEnd_date() != null && attendanceDate.isAfter(courseClass.getEnd_date())) {
            throw new BadRequestException("Attendance date must not be after class end date");
        }
        if (courseClass.getSlot() != null
                && !matchesScheduledWeekday(attendanceDate, (int) courseClass.getSlot().getWeekday())) {
            throw new BadRequestException("Attendance date does not match the class schedule");
        }
    }

    private boolean matchesScheduledWeekday(LocalDate attendanceDate, Integer scheduledWeekday) {
        if (scheduledWeekday == null) {
            return true;
        }

        int isoWeekday = attendanceDate.getDayOfWeek().getValue();
        // Accept both ISO weekday numbering (Mon=1) and existing VN-style seed data
        // (Mon=2).
        int vnStyleWeekday = isoWeekday == 7 ? 8 : isoWeekday + 1;
        return scheduledWeekday == isoWeekday || scheduledWeekday == vnStyleWeekday;
    }

    private String duplicateAttendanceMessage(AttendanceCreateRequest request) {
        return "Attendance already exists for student " + request.getStudentId()
                + " in class " + request.getCourseClassId()
                + " on " + request.getAttendanceDate();
    }

    private AttendanceResponse toResponse(Attendance attendance) {
        AttendanceResponse result = mapper.map(attendance, AttendanceResponse.class);
        result.setCourseClassId(attendance.getCourseClass().getId());
        result.setClassName(attendance.getCourseClass().getName());
        result.setStudentId(attendance.getStudent().getId());
        result.setStudentName(attendance.getStudent().getFull_name());
        result.setStatus(attendance.getStatus().name());
        if (attendance.getRecordedByUser() != null) {
            result.setRecordedByUserId(attendance.getRecordedByUser().getId());
            result.setRecordedByUsername(attendance.getRecordedByUser().getUsername());
        }

        return result;
    }
}
