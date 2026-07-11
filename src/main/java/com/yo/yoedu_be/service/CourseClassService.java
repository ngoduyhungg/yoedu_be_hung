package com.yo.yoedu_be.service;

import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.CourseClass;
import com.yo.yoedu_be.dto.courseclass.CourseClassCreateRequest;
import com.yo.yoedu_be.dto.courseclass.CourseClassResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface CourseClassService {
    Page<CourseClassResponse> findAll(Pageable pageable);
    CourseClassResponse create(CourseClassCreateRequest request) throws NotFoundException;
    CourseClass getCourseClassForLock(Integer id) throws NotFoundException;
    CourseClass getCourseClass(Integer id) throws NotFoundException;
}
