package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.Enrollment;
import com.yo.yoedu_be.dto.enrollment.EnrollmentCreateRequest;
import com.yo.yoedu_be.dto.enrollment.EnrollmentResponse;
import com.yo.yoedu_be.dto.enrollment.EnrollmentUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EnrollmentService {
    EnrollmentResponse create(EnrollmentCreateRequest request);
    Page<EnrollmentResponse> findByClassId(Integer classId, Pageable pageable);
    Enrollment getEnrollment(Integer studentId, Integer classId);
    EnrollmentResponse update(Integer id, EnrollmentUpdateRequest request);
    Page<EnrollmentResponse> findByStudentId(Integer studentId, Pageable pageable);
}