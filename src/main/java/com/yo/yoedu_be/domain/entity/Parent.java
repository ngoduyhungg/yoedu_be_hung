package com.yo.yoedu_be.domain.entity;

import com.yo.yoedu_be.domain.AuditableEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "parents")
public class Parent extends AuditableEntity {
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;
    @Column(length = 20)
    private String phone;
    @Column(length = 100)
    private String email;
    @Column(length = 255)
    private String address;
}
