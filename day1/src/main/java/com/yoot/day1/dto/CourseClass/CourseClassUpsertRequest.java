package com.yoot.day1.dto.CourseClass;

import com.yoot.day1.models.ClassStatus;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseClassUpsertRequest {

    @NotBlank
    @Size(max = 20)
    private String classCode;

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private Long courseId;

    @NotNull
    private Long roomId;

    @NotNull
    private Long scheduleSlotId;

    @NotNull
    private Long mainTeacherId;

    private Long assistantTeacherId;

    @NotNull
    private LocalDate startDate;

    private LocalDate endDate;

    @NotNull
    @Min(1)
    private Integer maxStudents;

    @NotNull
    @DecimalMin("0.0")
    private Double tuitionFee;

    @NotNull
    private ClassStatus status;
}