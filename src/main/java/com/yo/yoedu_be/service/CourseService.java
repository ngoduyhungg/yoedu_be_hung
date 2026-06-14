package com.yo.yoedu_be.service;

import com.yo.yoedu_be.dto.course.CourseResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface CourseService {
    List<CourseResponse> findAll();
    Optional<CourseResponse>
}
