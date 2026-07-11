package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.course.CourseResponse;
import com.yo.yoedu_be.dto.course.CourseUpsertRequest;
import com.yo.yoedu_be.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    @GetMapping
    public ApiResponse<List<CourseResponse>> findAll(){
        return ApiResponse.success(courseService.findAll());
    }
    @GetMapping("{id}")
    public ApiResponse findById(@PathVariable int id){
        Optional<CourseResponse> courseResponse = courseService.findById(id);
        if(courseResponse.isPresent()){
            return ApiResponse.success(courseResponse.get());
        }else {
            return ApiResponse.error("Not found");
        }
    }
    @PostMapping
    public ApiResponse<CourseResponse> create(@RequestBody @Valid CourseUpsertRequest req){
        return ApiResponse.success(courseService.create(req));
    }
    @PutMapping(value = "{id}")
    public ApiResponse<CourseResponse> update(@PathVariable Integer id,@RequestBody @Valid CourseUpsertRequest req){
        return ApiResponse.success(courseService.update(id, req));
    }
    @DeleteMapping(value = "{id}")
    public ApiResponse<Void> delete(@PathVariable int id){
        courseService.deleteById(id);
        return ApiResponse.successMessage("Course deleted successfully!");
    }
}
