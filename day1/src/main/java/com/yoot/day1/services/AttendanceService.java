package com.yoot.day1.services;

import com.yoot.day1.common.exception.BadRequestException;
import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.attendance.AttendanceCreateRequest;
import com.yoot.day1.dto.attendance.AttendanceResponse;

import java.util.List;

public interface AttendanceService {
    AttendanceResponse create(AttendanceCreateRequest request, String username) throws BadRequestException, NotFoundException;
    List<AttendanceResponse> findByClassId(Long classId);
}
