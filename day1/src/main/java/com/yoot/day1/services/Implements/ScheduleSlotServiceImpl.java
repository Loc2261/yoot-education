package com.yoot.day1.services.Implements;

import com.yoot.day1.models.entity.ScheduleSlot;
import com.yoot.day1.repositorys.ScheduleSlotRepository;
import com.yoot.day1.services.ScheduleSlotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScheduleSlotServiceImpl implements ScheduleSlotService {
    private final ScheduleSlotRepository scheduleSlotRepository;
    public List<ScheduleSlot> findAll() {
        return scheduleSlotRepository.findAll();
    }
    public Optional<ScheduleSlot> findById(long id) {
        return scheduleSlotRepository.findById(id);
    }
    public ScheduleSlot save(ScheduleSlot scheduleSlot) {
        return scheduleSlotRepository.save(scheduleSlot);
    }
    public void delete(Long id) {
        scheduleSlotRepository.deleteById(id);
    }


}
