package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.parent.ParentResponse;
import com.yo.yoedu_be.dto.parent.ParentUpsertRequest;
import com.yo.yoedu_be.service.ParentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/parent")
@RequiredArgsConstructor
public class ParentController {
    private final ParentService parentService;
    @GetMapping
    public ApiResponse<List<ParentResponse>> findAll(){
        return ApiResponse.success(parentService.findAll());
    }
    @GetMapping("{id}")
    public ApiResponse findById(@PathVariable int id){
        Optional<ParentResponse> result = parentService.findById(id);
        if(result.isPresent()){
            return ApiResponse.success(result.get());
        } else{
            return ApiResponse.error("Parent["+id+"] not found");
        }
    }
    @PostMapping
    public ApiResponse<ParentResponse> create(@Valid @RequestBody ParentUpsertRequest req){
        return ApiResponse.success(parentService.create(req));
    }
    @PutMapping("{id}")
    public ApiResponse<ParentResponse> update(@PathVariable int id,@Valid @RequestBody ParentUpsertRequest req){
        return ApiResponse.success(parentService.update(id, req));
    }
    @DeleteMapping("{id}")
    public ApiResponse<Void> delete(@PathVariable int id){
        parentService.deleteById(id);
        return ApiResponse.successMessage("Deleted Successfully");
    }
}
