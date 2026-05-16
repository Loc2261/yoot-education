package com.yoot.day1.services.Implements;

import com.yoot.day1.models.entity.Course;
import com.yoot.day1.models.entity.Parent;
import com.yoot.day1.repositorys.ParentRepository;
import com.yoot.day1.services.ParentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;

    @Override
    public List<Parent> findAll() {
        return parentRepository.findAll();
    }
    @Override
    public Optional<Parent> findById(Long id) {
        return parentRepository.findById(id);
    }
    @Override
    public Parent save(Parent parent) {
        return parentRepository.save(parent);
    }
    @Override
    public Parent update(Parent parent) {
        return parentRepository.save(parent);
    }
    @Override
    public void delete(Parent parent) {
        parentRepository.delete(parent);
    }
}
