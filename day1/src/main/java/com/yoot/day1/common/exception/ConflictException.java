package com.yoot.day1.common.exception;

import com.yoot.day1.common.ApiResponse;
import com.yoot.day1.dto.attendance.AttendanceCreateRequest;

public class ConflictException extends Exception {
public  ConflictException(String message) {
    super(message);
}
}
