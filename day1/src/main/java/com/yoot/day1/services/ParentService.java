package com.yoot.day1.services;

import com.yoot.day1.models.entity.Course;
import com.yoot.day1.models.entity.Parent;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ParentService {
    List<Parent> findAll();
    Optional<Parent> findById(Long id);
    Parent save(Parent parent);
    Parent update(Parent parent);
    void delete(Parent parent);

}
