package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.CourseClass;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CourseClassRepository extends JpaRepository<CourseClass, Long> {

}
