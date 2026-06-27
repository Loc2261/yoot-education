package com.yoot.day1.services.Implements;

import com.yoot.day1.common.exception.NotFoundException;
import com.yoot.day1.dto.student.StudentResponse;
import com.yoot.day1.dto.student.StudentUpsertRequest;
import com.yoot.day1.models.entity.Student;
import com.yoot.day1.repositorys.ParentRepository;
import com.yoot.day1.repositorys.StudentRepository;
import com.yoot.day1.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final ModelMapper modelMapper;

    private StudentResponse map(Student student) {
        return modelMapper.map(student, StudentResponse.class);
    }

    @Override
    public List<StudentResponse> findAll() {
        return studentRepository.findAll().stream()
                .map(this::map)
                .toList();
    }

    @Override
    public Optional<StudentResponse> findById(Long id) {
        return studentRepository.findById(id)
                .map(this::map);
    }

    @Override
    public StudentResponse create(StudentUpsertRequest req) {

        Student stu = modelMapper.map(req, Student.class);

        parentRepository.findById(req.parentId())
                .ifPresent(p -> stu.setParent(p));

        stu.setCreatedAt(LocalDateTime.now());
        stu.setUpdatedAt(LocalDateTime.now());

        Student result = studentRepository.save(stu);

        return map(result);
    }

    @Override
    public StudentResponse update(Long id, StudentUpsertRequest req) {

        Student stu = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        modelMapper.map(req, stu);

        if (req.parentId() != null) {
            parentRepository.findById(req.parentId())
                    .ifPresent(stu::setParent);
        }

        stu.setUpdatedAt(LocalDateTime.now());

        Student result = studentRepository.save(stu);

        return map(result);
    }

    @Override
    public void delete(Long id) {

        Student stu = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentRepository.delete(stu);
    }
    @Transactional(readOnly = true)
    public Student getStudentForParent(Long studentId, Long parentId) throws NotFoundException {
        Student student = getStudent(studentId);
        if (student.getParent() == null || !student.getParent().getId().equals(parentId)) {
            throw new org.springframework.security.access.AccessDeniedException("Student does not belong to current parent account");
        }
        return student;
    }

    public Student getStudent(Long id) throws NotFoundException {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Student> findByParentId(Long parentId) {
        return studentRepository.findByParentId(parentId);
    }
}
