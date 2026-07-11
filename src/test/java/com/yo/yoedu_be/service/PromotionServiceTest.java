package com.yo.yoedu_be.service;

import com.yo.yoedu_be.common.exception.BadRequestException;
import com.yo.yoedu_be.common.exception.NotFoundException;
import com.yo.yoedu_be.domain.entity.Promotion;
import com.yo.yoedu_be.domain.enums.DiscountType;
import com.yo.yoedu_be.dto.promotion.PromotionResponse;
import com.yo.yoedu_be.dto.promotion.PromotionUpsertRequest;
import com.yo.yoedu_be.repository.PromotionRepository;
import com.yo.yoedu_be.service.impl.PromotionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PromotionServiceTest {

    @Mock
    private PromotionRepository promotionRepository;

    @Spy
    private ModelMapper modelMapper = new ModelMapper();

    @InjectMocks
    private PromotionServiceImpl promotionService;

    private Promotion promotion;
    private PromotionUpsertRequest upsertRequest;

    @BeforeEach
    void setUp() {
        promotion = new Promotion();
        promotion.setId(1);
        promotion.setPromoCode("KM10");
        promotion.setName("Giảm 10%");
        promotion.setDiscountType(DiscountType.PERCENT);
        promotion.setDiscountValue(BigDecimal.valueOf(10.0));
        promotion.setStartDate(LocalDate.now());
        promotion.setEndDate(LocalDate.now().plusDays(10));
        promotion.setIsActive(true);
        promotion.setNote("Note 1");

        upsertRequest = new PromotionUpsertRequest();
        upsertRequest.setPromoCode("KM10");
        upsertRequest.setName("Giảm 10%");
        upsertRequest.setDiscountType(DiscountType.PERCENT);
        upsertRequest.setDiscountValue(BigDecimal.valueOf(10.0));
        upsertRequest.setStartDate(LocalDate.now());
        upsertRequest.setEndDate(LocalDate.now().plusDays(10));
        upsertRequest.setIsActive(true);
        upsertRequest.setNote("Note 1");
    }

    @Test
    void findAll_ShouldReturnList() {
        when(promotionRepository.findAll()).thenReturn(List.of(promotion));

        List<PromotionResponse> result = promotionService.findAll();

        assertEquals(1, result.size());
        assertEquals("KM10", result.getFirst().promoCode());
        verify(promotionRepository, times(1)).findAll();
    }

    @Test
    void findById_WhenExists_ShouldReturnPromotion() {
        when(promotionRepository.findById(1)).thenReturn(Optional.of(promotion));

        Optional<PromotionResponse> result = promotionService.findById(1);

        assertTrue(result.isPresent());
        assertEquals("KM10", result.get().promoCode());
    }

    @Test
    void findById_WhenNotExists_ShouldReturnEmpty() {
        when(promotionRepository.findById(2)).thenReturn(Optional.empty());

        Optional<PromotionResponse> result = promotionService.findById(2);

        assertTrue(result.isEmpty());
    }

    @Test
    void create_WithValidData_ShouldSave() {
        when(promotionRepository.findByPromoCode("KM10")).thenReturn(Optional.empty());
        when(promotionRepository.save(any(Promotion.class))).thenReturn(promotion);

        PromotionResponse result = promotionService.create(upsertRequest);

        assertNotNull(result);
        assertEquals("KM10", result.promoCode());
        verify(promotionRepository, times(1)).save(any(Promotion.class));
    }

    @Test
    void create_WithDuplicatePromoCode_ShouldThrowException() {
        when(promotionRepository.findByPromoCode("KM10")).thenReturn(Optional.of(promotion));

        assertThrows(BadRequestException.class, () -> promotionService.create(upsertRequest));
        verify(promotionRepository, never()).save(any(Promotion.class));
    }

    @Test
    void create_WithInvalidDates_ShouldThrowException() {
        upsertRequest.setStartDate(LocalDate.now().plusDays(5));
        upsertRequest.setEndDate(LocalDate.now());

        assertThrows(BadRequestException.class, () -> promotionService.create(upsertRequest));
        verify(promotionRepository, never()).save(any(Promotion.class));
    }

    @Test
    void update_WhenExists_ShouldSave() {
        when(promotionRepository.findById(1)).thenReturn(Optional.of(promotion));
        when(promotionRepository.findByPromoCode("KM10")).thenReturn(Optional.of(promotion));
        when(promotionRepository.save(any(Promotion.class))).thenReturn(promotion);

        PromotionResponse result = promotionService.update(1, upsertRequest);

        assertNotNull(result);
        assertEquals("KM10", result.promoCode());
        verify(promotionRepository, times(1)).save(any(Promotion.class));
    }

    @Test
    void update_WhenNotExists_ShouldThrowNotFound() {
        when(promotionRepository.findById(2)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> promotionService.update(2, upsertRequest));
        verify(promotionRepository, never()).save(any(Promotion.class));
    }

    @Test
    void delete_WhenExists_ShouldDelete() {
        when(promotionRepository.existsById(1)).thenReturn(true);
        doNothing().when(promotionRepository).deleteById(1);

        assertDoesNotThrow(() -> promotionService.deleteById(1));
        verify(promotionRepository, times(1)).deleteById(1);
    }

    @Test
    void delete_WhenNotExists_ShouldThrowNotFound() {
        when(promotionRepository.existsById(2)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> promotionService.deleteById(2));
        verify(promotionRepository, never()).deleteById(anyInt());
    }
}
