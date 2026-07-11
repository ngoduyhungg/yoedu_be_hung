package com.yo.yoedu_be.service;

import com.yo.yoedu_be.dto.teacher.TeacherResponse;
import com.yo.yoedu_be.dto.teacher.TeacherUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface TeacherService {
    List<TeacherResponse> findAll();
    Optional<TeacherResponse> findById(int id);
    TeacherResponse create(TeacherUpsertRequest req);
    TeacherResponse update(int id, TeacherUpsertRequest req);
    void deleteById(int id);
}
