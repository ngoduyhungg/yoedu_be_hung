package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Parent;
import com.yo.yoedu_be.dto.parent.ParentResponse;
import com.yo.yoedu_be.dto.parent.ParentUpsertRequest;
import com.yo.yoedu_be.repository.ParentRepository;
import com.yo.yoedu_be.service.ParentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ParentServiceImpl implements ParentService {
    private final ParentRepository parentRepository;
    private final ModelMapper mapper;

    private Parent toParent(ParentUpsertRequest req){
        return mapper.map(req, Parent.class);
    }
    private ParentResponse toParentResponse(Parent parent){
        return mapper.map(parent, ParentResponse.class);
    }
    public List<ParentResponse> findAll(){
        return parentRepository.findAll()
                .stream().map(this::toParentResponse).toList();
    }
    public Optional<ParentResponse> findById(int id){
        return parentRepository.findById(id).map(this::toParentResponse);
    }
    public ParentResponse create(ParentUpsertRequest req){
        Parent parent = toParent(req);
        Parent savedParent = parentRepository.save(parent);
        return toParentResponse(savedParent);
    }
    public ParentResponse update(int id,ParentUpsertRequest req){
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Parent not found"));
        mapper.map(req, parent);
        Parent savedParent = parentRepository.save(parent);
        return toParentResponse(savedParent);
    }
    public void deleteById(int id) {
        Parent parent = parentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Parent not found"));
        parentRepository.deleteById(id);
    }
}
