package com.yo.yoedu_be.service.impl;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Promotion;
import com.yo.yoedu_be.dto.promotion.PromotionResponse;
import com.yo.yoedu_be.dto.promotion.PromotionUpsertRequest;
import com.yo.yoedu_be.repository.PromotionRepository;
import com.yo.yoedu_be.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {
    private final PromotionRepository promotionRepository;
    private final ModelMapper mapper;

    private PromotionResponse toPromotionResponse(Promotion p) {
        return new PromotionResponse(
                p.getId(),
                p.getPromoCode(),
                p.getName(),
                p.getDiscountType() != null ? p.getDiscountType().name() : null,
                p.getDiscountValue(),
                p.getStartDate(),
                p.getEndDate(),
                p.getIsActive(),
                p.getNote(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }

    private void validateDates(PromotionUpsertRequest req) {
        if (req.getStartDate() != null && req.getEndDate() != null) {
            if (req.getStartDate().isAfter(req.getEndDate())) {
                throw new BadRequestException("Start date must be before or equal to end date");
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionResponse> findAll() {
        return promotionRepository.findAll().stream()
                .map(this::toPromotionResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PromotionResponse> findById(int id) {
        return promotionRepository.findById(id).map(this::toPromotionResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PromotionResponse> findByPromoCode(String promoCode) {
        return promotionRepository.findByPromoCode(promoCode).map(this::toPromotionResponse);
    }

    @Override
    @Transactional
    public PromotionResponse create(PromotionUpsertRequest req) {
        validateDates(req);

        if (promotionRepository.findByPromoCode(req.getPromoCode()).isPresent()) {
            throw new BadRequestException("Promo code already exists: " + req.getPromoCode());
        }

        Promotion promotion = mapper.map(req, Promotion.class);
        Promotion saved = promotionRepository.save(promotion);
        return toPromotionResponse(saved);
    }

    @Override
    @Transactional
    public PromotionResponse update(int id, PromotionUpsertRequest req) {
        validateDates(req);

        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Promotion not found with id: " + id));

        Optional<Promotion> existingPromoCode = promotionRepository.findByPromoCode(req.getPromoCode());
        if (existingPromoCode.isPresent() && existingPromoCode.get().getId() != id) {
            throw new BadRequestException("Promo code already exists: " + req.getPromoCode());
        }

        mapper.map(req, promotion);
        Promotion saved = promotionRepository.save(promotion);
        return toPromotionResponse(saved);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        if (!promotionRepository.existsById(id)) {
            throw new NotFoundException("Promotion not found with id: " + id);
        }
        promotionRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Promotion getPromotion(int id) {
        return promotionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Promotion not found with id: " + id));
    }
}
