package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Enrollment;
import com.yo.yoedu_be.domain.enums.EnrollmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    boolean existsByStudentIdAndCourseClassId(Integer studentId, Integer courseClassId);

    long countByCourseClassIdAndStatus(Integer courseClassId, EnrollmentStatus status);

    Optional<Enrollment> findByStudentIdAndCourseClassId(Integer studentId, Integer courseClassId);

    Page<Enrollment> findByCourseClassId(Integer courseClassId, Pageable pageable);

    Page<Enrollment> findByStudentId(Integer studentId, Pageable pageable);
}