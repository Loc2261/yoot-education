package com.yoot.day1.services;

import com.yoot.day1.models.entity.ScheduleSlot;
import com.yoot.day1.repositorys.CourseRepository;
import com.yoot.day1.repositorys.ScheduleSlotRepository;

import java.util.List;
import java.util.Optional;

public interface ScheduleSlotService  {
    public List<ScheduleSlot> findAll() ;

    Optional<ScheduleSlot> findById(long id) ;

    public ScheduleSlot save(ScheduleSlot scheduleSlot) ;

    public void delete(Long id);

}
