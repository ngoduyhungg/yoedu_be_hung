package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.student.StudentResponse;
import com.yo.yoedu_be.dto.student.StudentUpsertRequest;
import com.yo.yoedu_be.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping
    public ApiResponse<List<StudentResponse>> findAll(){
        return ApiResponse.success(studentService.findAll());
    }
    @GetMapping("{id}")
    public ApiResponse findById(@PathVariable int id){
        Optional<StudentResponse> result = studentService.findById(id);
        if(result.isPresent()){
            return ApiResponse.success(result.get());
        } else{
            return ApiResponse.error("Student["+id+"] not found");
        }
    }
    @PostMapping
    public ApiResponse<StudentResponse> create(@Valid @RequestBody StudentUpsertRequest req){
        return ApiResponse.success(studentService.create(req));
    }
    @PutMapping("{id}")
    public ApiResponse<StudentResponse> update(@PathVariable int id,@Valid @RequestBody StudentUpsertRequest req){
        return ApiResponse.success(studentService.update(id, req));
    }
    @DeleteMapping("{id}")
    public ApiResponse<Void> delete(@PathVariable int id){
        studentService.deleteById(id);
        return ApiResponse.successMessage("Delete successfully!");
    }
}