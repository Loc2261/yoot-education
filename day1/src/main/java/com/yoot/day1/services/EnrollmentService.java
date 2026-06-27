package com.yoot.day1.services;

import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.Enrollment.EnrollmentCreateRequest;
import com.yoot.day1.dto.Enrollment.EnrollmentResponse;
import com.yoot.day1.models.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {
    EnrollmentResponse create(EnrollmentCreateRequest request) throws BadRequestException, NotFoundException;

    List<EnrollmentResponse> findByClassId(Long classId);

    List<EnrollmentResponse> findByStudentId(Long studentId);

    Enrollment getEnrollment(Long studentId, Long classId) throws BadRequestException;
}
