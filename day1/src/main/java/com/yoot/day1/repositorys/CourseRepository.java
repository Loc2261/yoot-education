package com.yoot.day1.repositorys;

import com.yoot.day1.models.entity.Course;
import com.yoot.day1.models.entity.CourseClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface CourseRepository extends JpaRepository<Course,Long> {
    @Query("SELECT o FROM Course o WHERE o.isActive = true")
    List<Course> findByCourseActive();

}
