package com.yoot.day1.services;

import com.yoot.day1.dto.CourseClass.CourseClassResponse;
import com.yoot.day1.dto.CourseClass.CourseClassUpsertRequest;
import com.yoot.day1.models.entity.CourseClass;

import java.util.List;
import java.util.Optional;

public interface CourseClassService {

    Optional<CourseClassResponse> findById(Long id);
    List<CourseClassResponse> findAll();
    CourseClassResponse create(CourseClassUpsertRequest rq);
    CourseClassResponse update(Long id, CourseClassUpsertRequest rq);
    void delete(Long id);
    CourseClass getCourseClass(Long id);
}
