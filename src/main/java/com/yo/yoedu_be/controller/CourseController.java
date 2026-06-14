package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.course.CourseResponse;
import com.yo.yoedu_be.dto.course.CourseUpsertRequest;
import com.yo.yoedu_be.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    @GetMapping
    public ApiResponse<List<CourseResponse>> findAll(){
        return ApiResponse.success(courseService.findAll());
    }
    public ApiResponse findById(Integer id){
        Optional<CourseResponse> courseResponse = courseService.findById(id);
        if(courseResponse.isPresent()){
            return ApiResponse.success(courseResponse.get());
        }else {
            return ApiResponse.error("Not found");
        }
    }
    @PostMapping
    public CourseResponse create(CourseUpsertRequest req){
        return courseService.create(req);
    }
    @PutMapping(value = "{id}")
    public CourseResponse update(@PathVariable Integer id, CourseUpsertRequest req){
        return courseService.update(id, req);
    }
    @DeleteMapping(value = "{id}")
    public CourseResponse delete(@PathVariable)
}
