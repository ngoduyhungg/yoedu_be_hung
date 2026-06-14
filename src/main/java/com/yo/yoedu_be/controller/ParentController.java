package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.domain.entity.Parent;
import com.yo.yoedu_be.repository.ParentRepository;
import com.yo.yoedu_be.service.ParentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/parent")
@RequiredArgsConstructor
public class ParentController {
    private final ParentService parentService;
    @GetMapping
    public List<Parent> getParents(){
        return parentService.findAll();
    }
}
