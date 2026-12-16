package com.cardpocket.service.impl;

import com.cardpocket.dto.request.LoyaltyCardRequest;
import com.cardpocket.dto.response.LoyaltyCardResponse;
import com.cardpocket.entity.LoyaltyCard;
import com.cardpocket.exception.ResourceNotFoundException;
import com.cardpocket.mapper.LoyaltyCardMapper;
import com.cardpocket.repository.LoyaltyCardRepository;
import com.cardpocket.service.LoyaltyCardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoyaltyCardServiceImpl implements LoyaltyCardService {

    private final LoyaltyCardRepository loyaltyCardRepository;
    private final LoyaltyCardMapper loyaltyCardMapper;

    @Override
    public List<LoyaltyCardResponse> getAllCards() {
        return loyaltyCardRepository.findAllByOrderByStoreNameAsc().stream()
                .map(loyaltyCardMapper::toResponse)
                .toList();
    }

    @Override
    public LoyaltyCardResponse getCardById(Long id) {
        return loyaltyCardMapper.toResponse(findCardOrThrow(id));
    }

    @Override
    @Transactional
    public LoyaltyCardResponse createCard(LoyaltyCardRequest request) {
        LoyaltyCard saved = loyaltyCardRepository.save(loyaltyCardMapper.toEntity(request));
        log.debug("Created loyalty card {} for store '{}'", saved.getId(), saved.getStoreName());
        return loyaltyCardMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public LoyaltyCardResponse updateCard(Long id, LoyaltyCardRequest request) {
        LoyaltyCard card = findCardOrThrow(id);
        loyaltyCardMapper.updateEntity(card, request);
        // Flush so the response carries the new updatedAt timestamp.
        return loyaltyCardMapper.toResponse(loyaltyCardRepository.saveAndFlush(card));
    }

    @Override
    @Transactional
    public void deleteCard(Long id) {
        loyaltyCardRepository.delete(findCardOrThrow(id));
        log.debug("Deleted loyalty card {}", id);
    }

    private LoyaltyCard findCardOrThrow(Long id) {
        return loyaltyCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loyalty card", id));
    }
}
