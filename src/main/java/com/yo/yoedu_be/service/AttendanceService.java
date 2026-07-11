package com.yo.yoedu_be.service;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.dto.attendance.AttendanceBulkRequest;
import com.yo.yoedu_be.dto.attendance.AttendanceCreateRequest;
import com.yo.yoedu_be.dto.attendance.AttendanceResponse;
import com.yo.yoedu_be.dto.attendance.AttendanceUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AttendanceService {
    AttendanceResponse create(AttendanceCreateRequest request, String user);
    Page<AttendanceResponse> findByClassId(Integer classId, Pageable pageable);
    Page<AttendanceResponse> findByStudentId(Integer studentId, Pageable pageable);
    AttendanceResponse update(Integer id, AttendanceUpdateRequest request, String username) throws BadRequestException;
    List<AttendanceResponse> bulkSave(AttendanceBulkRequest request, String username);

}
