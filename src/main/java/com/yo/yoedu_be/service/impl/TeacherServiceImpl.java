package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Teacher;
import com.yo.yoedu_be.dto.teacher.TeacherResponse;
import com.yo.yoedu_be.dto.teacher.TeacherUpsertRequest;
import com.yo.yoedu_be.repository.TeacherRepository;
import com.yo.yoedu_be.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;
    private final ModelMapper mapper;

    private Teacher toTeacher(TeacherUpsertRequest req){
        return mapper.map(req, Teacher.class);
    }
    private TeacherResponse toTeacherResponse(Teacher teacher){
        return mapper.map(teacher, TeacherResponse.class);
    }
    public List<TeacherResponse> findAll(){
        return teacherRepository.findAll()
                .stream().map(this::toTeacherResponse).toList();
    }
    public Optional<TeacherResponse> findById(int id){
        return teacherRepository.findById(id).map(this::toTeacherResponse);
    }
    public TeacherResponse create(TeacherUpsertRequest req){
        Teacher teacher = toTeacher(req);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return toTeacherResponse(savedTeacher);
    }
    public TeacherResponse update(int id,TeacherUpsertRequest req){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        mapper.map(req, teacher);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return toTeacherResponse(savedTeacher);
    }
    public void deleteById(int id) {
        teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        teacherRepository.deleteById(id);
    }
}
