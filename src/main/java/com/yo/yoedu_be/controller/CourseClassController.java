package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.dto.courseclass.CourseClassCreateRequest;
import com.yo.yoedu_be.dto.courseclass.CourseClassResponse;
import com.yo.yoedu_be.service.CourseClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/api/course-class")
@RequiredArgsConstructor
public class CourseClassController {
    private final CourseClassService courseClassService;

    @GetMapping
    public ApiResponse<Page<CourseClassResponse>> findAll(Pageable pageable) {
        return ApiResponse.success(courseClassService.findAll(pageable));
    }

    @PostMapping
    public ApiResponse<CourseClassResponse> create(@Valid @RequestBody CourseClassCreateRequest request) throws NotFoundException {
        return ApiResponse.success("Class created", courseClassService.create(request));
    }
}
