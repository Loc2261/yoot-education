package com.yoot.day1.services;

import com.yoot.day1.models.entity.Teacher;


import java.util.List;
import java.util.Optional;

public interface TeacherService {
    List<Teacher> findAll();

    Teacher getTeacherById(Long id);

    Teacher saveTeacher(Teacher teacher);

    void deleteTeacher(Teacher teacher);

    Teacher updateTeacher(Teacher teacher);

}
