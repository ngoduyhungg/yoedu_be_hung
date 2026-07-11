package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Parent;
import com.yo.yoedu_be.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParentRepository extends JpaRepository<Parent, Integer> {
}
