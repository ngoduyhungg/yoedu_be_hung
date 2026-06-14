package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.domain.entity.Course;
import com.yo.yoedu_be.dto.course.CourseResponse;
import com.yo.yoedu_be.dto.course.CourseUpsertRequest;
import com.yo.yoedu_be.repository.CourseRepository;
import com.yo.yoedu_be.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ModelMapper mapper;

    private Course toCourse(CourseUpsertRequest req){
        return mapper.map(req, Course.class);
    }
    private CourseResponse toCourseResponse(Course course){
        return mapper.map(course, CourseResponse.class);
    }
    public List<CourseResponse> findAll(){
        return courseRepository.findAll()
                .stream().map(this::toCourseResponse).toList();
    }
    public Optional<CourseResponse> findById(int id){
        return CourseResponse.findById(id).map(this::toCourseResponse);
    }
}
