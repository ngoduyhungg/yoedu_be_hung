package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    public List<Course> findById(int id);
}
