package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.Parent;
import com.yo.yoedu_be.repository.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParentService {
    private final ParentRepository parentRepository;
    public List<Parent> findAll(){ return parentRepository.findAll();}
}
