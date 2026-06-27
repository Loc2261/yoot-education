package com.yoot.day1.services.Implements;

import com.yoot.day1.dto.teacher.TeacherResponse;
import com.yoot.day1.dto.teacher.TeacherUpsertRequest;
import com.yoot.day1.models.entity.Teacher;
import com.yoot.day1.repositorys.TeacherRepository;
import com.yoot.day1.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
   private final TeacherRepository teacherRepository;
   private final ModelMapper mapper;

    private TeacherResponse map(Teacher teacher) {
        return mapper.map(teacher, TeacherResponse.class);
    }

    @Override
    public List<TeacherResponse> findAll(){
        return teacherRepository.findAll().stream()
                .map(this::map)
                .toList();
    }

    @Override
    public Optional<TeacherResponse> findById(Long id) {
        return teacherRepository.findById(id)
                .map(this::map);
    }
    
    @Override
    public TeacherResponse create(TeacherUpsertRequest req) {
        Teacher teacher = mapper.map(req, Teacher.class);
        teacher.setFull_name(req.fullName());
        teacher.setActive(req.active());
        Teacher result = teacherRepository.save(teacher);
        return map(result);
    }

    @Override
    public TeacherResponse update(Long id, TeacherUpsertRequest req) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        mapper.map(req, teacher);
        teacher.setFull_name(req.fullName());
        teacher.setActive(req.active());
        Teacher result = teacherRepository.save(teacher);
        return map(result);
    }

    @Override
    public void delete(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        teacherRepository.delete(teacher);
    }

}
