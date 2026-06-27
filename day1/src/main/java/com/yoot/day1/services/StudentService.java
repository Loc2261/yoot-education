package com.yoot.day1.services;

import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.student.StudentResponse;
import com.yoot.day1.dto.student.StudentUpsertRequest;
import com.yoot.day1.models.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<StudentResponse> findAll();

    Optional<StudentResponse> findById(Long id);

    StudentResponse create(StudentUpsertRequest req);

    StudentResponse update(Long id, StudentUpsertRequest req);

    void delete(Long id);
    Student getStudent(Long id) ;
    Student getStudentForParent(Long studentId, Long parentId);
    List<Student> findByParentId(Long parentId);


}
