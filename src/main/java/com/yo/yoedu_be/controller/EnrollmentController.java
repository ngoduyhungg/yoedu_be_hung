package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.dto.enrollment.EnrollmentCreateRequest;
import com.yo.yoedu_be.dto.enrollment.EnrollmentResponse;
import com.yo.yoedu_be.dto.enrollment.EnrollmentUpdateRequest;
import com.yo.yoedu_be.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public ApiResponse<EnrollmentResponse> create(@Valid @RequestBody EnrollmentCreateRequest request) throws BadRequestException {
        return ApiResponse.success("Enrollment created", enrollmentService.create(request));
    }

    @GetMapping("/class/{classId}")
    public ApiResponse<Page<EnrollmentResponse>> findByClassId(@PathVariable Integer classId, Pageable pageable) {
        return ApiResponse.success(enrollmentService.findByClassId(classId, pageable));
    }

    @PutMapping("/{id}")
    public ApiResponse<EnrollmentResponse> update(@PathVariable Integer id, @Valid @RequestBody EnrollmentUpdateRequest request) {
        return ApiResponse.success("Enrollment updated", enrollmentService.update(id, request));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<Page<EnrollmentResponse>> findByStudentId(@PathVariable Integer studentId, Pageable pageable) {
        return ApiResponse.success(enrollmentService.findByStudentId(studentId, pageable));
    }
}