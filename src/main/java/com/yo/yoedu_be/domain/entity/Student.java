package com.yo.yoedu_be.domain.entity;

import com.yo.yoedu_be.domain.AuditableEntity;
import com.yo.yoedu_be.domain.enums.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Auditable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name="students")
public class Student extends AuditableEntity {
    @Column(name = "student_code")
    private String studentCode;
    private String fullName;
    private LocalDate dateOfBirth;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private String gradeLevel;
    private String schoolName;
    private String phone;
    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Parent parent;
    @Enumerated(EnumType.STRING)
    private Status status;
    private BigDecimal latestScore;
    private String note;
}
