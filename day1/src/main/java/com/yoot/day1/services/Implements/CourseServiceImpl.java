package com.yoot.day1.services.Implements;

import com.yoot.day1.models.entity.Course;
import com.yoot.day1.repositorys.CourseRepository;
import com.yoot.day1.services.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    @Override
    public List<Course> findAll() {
        return courseRepository.findAll();
    }
    @Override
    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }
    @Override
    public Course save(Course course) {
        return courseRepository.save(course);
    }
    @Override
    public Course update(Course course) {
        return courseRepository.save(course);
    }
    @Override
    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }
    @Override
    public List<Course> findByCourseActive() {
        return courseRepository.findByCourseActive();
    }
}
