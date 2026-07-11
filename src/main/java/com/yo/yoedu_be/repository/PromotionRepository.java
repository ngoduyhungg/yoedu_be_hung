package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PromotionRepository extends JpaRepository<Promotion, Integer> {
    Optional<Promotion> findByPromoCode(String promoCode);
    List<Promotion> findByIsActiveTrue();
}
