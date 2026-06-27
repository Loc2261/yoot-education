package com.yoot.day1.services.Implements;

import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.CourseClass.CourseClassResponse;
import com.yoot.day1.dto.CourseClass.CourseClassUpsertRequest;
import com.yoot.day1.models.entity.CourseClass;
import com.yoot.day1.repositorys.*;
import com.yoot.day1.services.CourseClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
    public class CourseClassServiceImpl implements CourseClassService {

    private final CourseClassRepository courseClassRepository;

    private final ScheduleSlotRepository scheduleSlotRepository;

    private final CourseRepository courseRepository;

    private final TeacherRepository teacherRepository;

    private final RoomRepository roomRepository;

    CourseClassResponse toCourseClassResponse(CourseClass cc) {
        return new CourseClassResponse(
                cc.getId(),
                cc.getClass_code(),
                cc.getName(),
                cc.getCourse() != null ? cc.getCourse().getName() : null,
                cc.getRoom() != null ? cc.getRoom().getName() : null,
                cc.getSlot() != null ? cc.getSlot().getSlot_code() : null,
                cc.getMainTeacher() != null ? cc.getMainTeacher().getFull_name() : null,
                cc.getAssistantTeacher() != null ? cc.getAssistantTeacher().getFull_name() : null,
                cc.getStart_date(),
                cc.getEnd_date(),
                cc.getMax_students(),
                cc.getTuition_fee(),
                cc.getStatus()
        );
    }

    CourseClass copyToCourseClass(CourseClassUpsertRequest req, CourseClass cc) {
        cc.setClass_code(req.getClassCode());
        cc.setName(req.getName());
        cc.setStart_date(req.getStartDate());
        cc.setEnd_date(req.getEndDate());
        cc.setMax_students(req.getMaxStudents());
        cc.setTuition_fee(req.getTuitionFee().floatValue());
        cc.setStatus(req.getStatus());

        if (req.getCourseId() != null) {
            courseRepository.findById(req.getCourseId()).ifPresent(cc::setCourse);
        }

        if (req.getScheduleSlotId() != null) {
            scheduleSlotRepository.findById(req.getScheduleSlotId()).ifPresent(cc::setSlot);
        }

        if (req.getRoomId() != null) {
            roomRepository.findById(req.getRoomId()).ifPresent(cc::setRoom);
        }

        if (req.getMainTeacherId() != null) {
            teacherRepository.findById(req.getMainTeacherId()).ifPresent(cc::setMainTeacher);
        }

        if (req.getAssistantTeacherId() != null) {
            teacherRepository.findById(req.getAssistantTeacherId()).ifPresent(cc::setAssistantTeacher);
        } else {
            cc.setAssistantTeacher(null);
        }

        return cc;
    }
    @Override
    public List<CourseClassResponse> findAll() {
        return courseClassRepository.findAll().stream()
                .map(this::toCourseClassResponse)
                .toList();
    }
    @Override
    public Optional<CourseClassResponse> findById(Long id) {
        return courseClassRepository.findById(id)
                .map(this::toCourseClassResponse);
    }
    @Override
    public CourseClassResponse create(CourseClassUpsertRequest req) {
        CourseClass cc = new CourseClass();
        copyToCourseClass(req, cc);

        CourseClass result = courseClassRepository.save(cc);
        return toCourseClassResponse(result);
    }
    @Override
    public CourseClassResponse update(Long id, CourseClassUpsertRequest req) throws NotFoundException {
        Optional<CourseClass> courseClass = courseClassRepository.findById(id);
        if (courseClass.isPresent()) {
            CourseClass cc = courseClass.get();

            copyToCourseClass(req, cc);

            CourseClass result = courseClassRepository.save(cc);
            return toCourseClassResponse(result);
        } else {
            throw new NotFoundException("Course not exists");
        }
    }
    @Transactional(readOnly = true)
    public CourseClass getCourseClass(Long id) throws NotFoundException {
        return courseClassRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course class not found: " + id));
    }
    @Override
    public void delete(Long id) {
        courseClassRepository.deleteById(id);
    }
}
