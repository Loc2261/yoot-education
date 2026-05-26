package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    boolean existsByCourseClassIdAndStudentIdAndAttendanceDate(Long courseClassId, Long studentId, LocalDate attendanceDate);
    List<Attendance> findByCourseClassId(Long courseId);
    List<Attendance> findByStudentId(Long studentId);
}

