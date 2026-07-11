package com.yo.yoedu_be.service;

import com.yo.yoedu_be.dto.parent.ParentResponse;
import com.yo.yoedu_be.dto.parent.ParentUpsertRequest;

import java.util.List;
import java.util.Optional;

public interface ParentService {
    List<ParentResponse> findAll();
    Optional<ParentResponse> findById(int id);
    ParentResponse create(ParentUpsertRequest req);
    ParentResponse update(int id, ParentUpsertRequest req);
    void deleteById(int id);
}
