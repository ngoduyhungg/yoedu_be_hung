package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Parent;
import com.yo.yoedu_be.domain.entity.Student;
import com.yo.yoedu_be.dto.student.StudentResponse;
import com.yo.yoedu_be.dto.student.StudentUpsertRequest;
import com.yo.yoedu_be.repository.ParentRepository;
import com.yo.yoedu_be.repository.StudentRepository;
import com.yo.yoedu_be.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final ModelMapper mapper;

    private Parent findParent(int parentId) {
        return parentRepository.findById(parentId)
                .orElseThrow(() -> new NotFoundException("Parent not found"));
    }

    private StudentResponse toStudentResponse(Student student){
        Parent parent = student.getParent();
        return new StudentResponse(
                student.getId(),
                student.getStudentCode(),
                student.getFullName(),
                student.getDateOfBirth(),
                student.getGender() != null ? student.getGender().name() : null,
                student.getGradeLevel(),
                student.getSchoolName(),
                student.getPhone(),
                parent != null ? parent.getId() : null,
                parent != null ? parent.getFullName() : null,
                student.getStatus() != null ? student.getStatus().name() : null,
                student.getLatestScore(),
                student.getNote(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }

    private Student toStudent(StudentUpsertRequest req){
        Student student = mapper.map(req, Student.class);
        student.setParent(findParent(req.getParentId()));
        return student;
    }
    public List<StudentResponse> findAll(){
        return studentRepository.findAll().stream().map(this::toStudentResponse).toList();
    }
    public Optional<StudentResponse> findById(int id){
        return studentRepository.findById(id).map(this::toStudentResponse);
    }
    public StudentResponse create(StudentUpsertRequest req){
        Student student = toStudent(req);
        Student savedStudent = studentRepository.save(student);
        return toStudentResponse(savedStudent);
    }
    public StudentResponse update(int id, StudentUpsertRequest req){
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        mapper.map(req, student);
        student.setParent(findParent(req.getParentId()));
        Student savedStudent = studentRepository.save(student);
        return toStudentResponse(savedStudent);
    }
    public void deleteById(int id){
        if (!studentRepository.existsById(id)) {
            throw new NotFoundException("Student not found");
        }
        studentRepository.deleteById(id);
    }
    public List<StudentResponse> findByStudentCode(String code){
        return studentRepository.findByStudentCodeLike("%"+code+"%")
                .stream().map(this::toStudentResponse).toList();
    }
    @Override
    public Student getStudent (int id){
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));
    }
    @Transactional(readOnly = true)
    public Student getStudentForParent(Integer studentId, Integer parentId) {
        Student student = getStudent(studentId);
        if (student.getParent() == null || student.getParent().getId() != parentId) {
            throw new org.springframework.security.access.AccessDeniedException("Student does not belong to current parent account");
        }
        return student;
    }
}
