package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.common.ApiResponse;
import com.yo.yoedu_be.dto.promotion.PromotionResponse;
import com.yo.yoedu_be.dto.promotion.PromotionUpsertRequest;
import com.yo.yoedu_be.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/promotion")
@RequiredArgsConstructor
public class PromotionController {
    private final PromotionService promotionService;

    @GetMapping
    public ApiResponse<List<PromotionResponse>> findAll() {
        return ApiResponse.success(promotionService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse findById(@PathVariable int id) {
        Optional<PromotionResponse> result = promotionService.findById(id);
        if (result.isPresent()) {
            return ApiResponse.success(result.get());
        } else {
            return ApiResponse.error("Promotion with ID [" + id + "] not found");
        }
    }

    @GetMapping("/code/{code}")
    public ApiResponse findByPromoCode(@PathVariable String code) {
        Optional<PromotionResponse> result = promotionService.findByPromoCode(code);
        if (result.isPresent()) {
            return ApiResponse.success(result.get());
        } else {
            return ApiResponse.error("Promotion with code [" + code + "] not found");
        }
    }

    @PostMapping
    public ApiResponse<PromotionResponse> create(@Valid @RequestBody PromotionUpsertRequest req) {
        return ApiResponse.success("Promotion created successfully", promotionService.create(req));
    }

    @PutMapping("/{id}")
    public ApiResponse<PromotionResponse> update(@PathVariable int id, @Valid @RequestBody PromotionUpsertRequest req) {
        return ApiResponse.success("Promotion updated successfully", promotionService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        promotionService.deleteById(id);
        return ApiResponse.successMessage("Promotion deleted successfully!");
    }
}
