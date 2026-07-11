package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.Student;
import com.yo.yoedu_be.dto.student.StudentResponse;
import com.yo.yoedu_be.dto.student.StudentUpsertRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface StudentService {
    List<StudentResponse> findAll();
    Optional<StudentResponse> findById(int id);
    StudentResponse create(StudentUpsertRequest req);
    StudentResponse update(int id, StudentUpsertRequest req);
    void deleteById(int id);
    List<StudentResponse> findByStudentCode(String code);
    Student getStudent(int id);
    Student getStudentForParent(Integer studentId, Integer parentId);
}
