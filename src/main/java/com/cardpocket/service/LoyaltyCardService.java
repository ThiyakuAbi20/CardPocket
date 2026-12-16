package com.cardpocket.service;

import com.cardpocket.dto.request.LoyaltyCardRequest;
import com.cardpocket.dto.response.LoyaltyCardResponse;
import com.cardpocket.exception.ResourceNotFoundException;

import java.util.List;

/** Business operations on loyalty cards. */
public interface LoyaltyCardService {

    /** All cards, sorted by store name. */
    List<LoyaltyCardResponse> getAllCards();

    /** @throws ResourceNotFoundException if no card has this id */
    LoyaltyCardResponse getCardById(Long id);

    LoyaltyCardResponse createCard(LoyaltyCardRequest request);

    /** @throws ResourceNotFoundException if no card has this id */
    LoyaltyCardResponse updateCard(Long id, LoyaltyCardRequest request);

    /** @throws ResourceNotFoundException if no card has this id */
    void deleteCard(Long id);
}
