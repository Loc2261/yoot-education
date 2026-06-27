package com.yoot.day1.repositorys;

import com.yoot.day1.models.EnrollmentStatus;
import com.yoot.day1.models.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndCourseClassId(Long studentId, Long courseClassId);

    long countByCourseClassIdAndStatus(Long courseClassId, EnrollmentStatus status);

    List<Enrollment> findByCourseClassId(Long courseClassId);

    Optional<Enrollment> findByStudentIdAndCourseClassId(Long studentId, Long courseClassId);

    List<Enrollment> findByStudentId(Long studentId);
}
