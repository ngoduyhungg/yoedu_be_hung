package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    public List<Student> findByStudentCodeLike(String studentCode);
}
