package com.yoot.day1.services;

import com.yoot.day1.common.exception.ConflictException;
import com.yoot.day1.dto.LearningResult.LearningResultCreateRequest;
import com.yoot.day1.dto.LearningResult.LearningResultResponse;
import com.yoot.day1.models.entity.LearningResult;

import java.util.List;

public interface LearningResultService {
    LearningResultResponse create(LearningResultCreateRequest request, String username) throws ConflictException;
    List<LearningResultResponse> findByStudentId(Long studentId, String username);

}
