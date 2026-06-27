package com.yoot.day1.services;

import com.yoot.day1.dto.teacher.TeacherResponse;
import com.yoot.day1.dto.teacher.TeacherUpsertRequest;


import java.util.List;
import java.util.Optional;

public interface TeacherService {
    List<TeacherResponse> findAll();

    Optional<TeacherResponse> findById(Long id);

    TeacherResponse create(TeacherUpsertRequest req);

    TeacherResponse update(Long id, TeacherUpsertRequest req);

    void delete(Long id);

}
