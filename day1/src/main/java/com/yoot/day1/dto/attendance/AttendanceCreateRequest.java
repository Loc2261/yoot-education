package com.yoot.day1.dto.attendance;

import com.fasterxml.jackson.annotation.JsonAlias;

import com.yoot.day1.models.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceCreateRequest {

    @NotNull
    Long courseClassId;

    @NotNull
    @JsonAlias("StudentId")
    Long studentId;

    LocalDate attendanceDate;

    @NotNull
    AttendanceStatus status;

    @Size(max = 255)
    String note;

}