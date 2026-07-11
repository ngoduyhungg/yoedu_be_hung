package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.common.exception.NotFoundException; // Hãy đảm bảo import cái này
import com.yo.yoedu_be.dto.teacher.TeacherResponse;
import com.yo.yoedu_be.dto.teacher.TeacherUpsertRequest;
import com.yo.yoedu_be.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public ApiResponse<List<TeacherResponse>> findAll() {
        return ApiResponse.success(teacherService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<TeacherResponse> findById(@PathVariable int id) {
        // Bóc tách Optional, nếu rỗng thì ném lỗi Not Found
        TeacherResponse response = teacherService.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found with id: " + id));
        return ApiResponse.success(response);
    }

    @PostMapping
    public ApiResponse<TeacherResponse> create(@Valid @RequestBody TeacherUpsertRequest request) {
        return ApiResponse.success(teacherService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<TeacherResponse> update(@PathVariable int id, @Valid @RequestBody TeacherUpsertRequest request) {
        return ApiResponse.success(teacherService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        teacherService.deleteById(id);
        return ApiResponse.successMessage("Deleted teacher successfully");
    }
}