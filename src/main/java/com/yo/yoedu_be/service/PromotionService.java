package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.Promotion;
import com.yo.yoedu_be.dto.promotion.PromotionResponse;
import com.yo.yoedu_be.dto.promotion.PromotionUpsertRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface PromotionService {
    List<PromotionResponse> findAll();
    Optional<PromotionResponse> findById(int id);
    Optional<PromotionResponse> findByPromoCode(String promoCode);
    PromotionResponse create(PromotionUpsertRequest req);
    PromotionResponse update(int id, PromotionUpsertRequest req);
    void deleteById(int id);
    Promotion getPromotion(int id);
}
