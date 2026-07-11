package com.yo.yoedu_be.service;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.domain.entity.LearningResult;
import com.yo.yoedu_be.dto.learning.LearningResultCreateRequest;
import com.yo.yoedu_be.dto.learning.LearningResultResponse;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

public interface LearningResultService {
    LearningResultResponse create(LearningResultCreateRequest request, String username);
    List<LearningResultResponse> findByStudentId(Integer studentId, String username) throws BadRequestException;
}
