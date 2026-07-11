package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}
