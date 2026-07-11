package com.yo.yoedu_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yo.yoedu_be.domain.entity.LearningResult;
import org.springframework.stereotype.Repository;

@Repository
public interface LearningResultRepository extends JpaRepository<LearningResult, Integer> {
    boolean existsByStudentIdAndCourseClassIdAndResultMonth(Integer studentId, Integer courseClassId, java.time.LocalDate resultMonth);

    java.util.List<LearningResult> findByStudentId(Integer studentId);
}
