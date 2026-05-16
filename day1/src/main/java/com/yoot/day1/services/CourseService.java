package com.yoot.day1.services;

import com.yoot.day1.models.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    List<Course> findAll();
    Optional<Course> findById(Long id);
    Course save(Course course);
    Course update(Course course);
     void deleteById(Long id);
}
