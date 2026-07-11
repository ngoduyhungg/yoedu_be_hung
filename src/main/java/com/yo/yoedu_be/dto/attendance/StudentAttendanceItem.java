package com.yo.yoedu_be.dto.attendance;

import com.yo.yoedu_be.domain.enums.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentAttendanceItem {
    @NotNull
    private Integer studentId;

    @NotNull
    private AttendanceStatus status;

    @Size(max = 255)
    private String note;
}
