package com.cardpocket.mapper;

import com.cardpocket.dto.request.LoyaltyCardRequest;
import com.cardpocket.dto.response.LoyaltyCardResponse;
import com.cardpocket.entity.LoyaltyCard;
import org.springframework.stereotype.Component;

/** Converts between {@link LoyaltyCard} entities and their DTOs. */
@Component
public class LoyaltyCardMapper {

    public LoyaltyCard toEntity(LoyaltyCardRequest request) {
        LoyaltyCard card = new LoyaltyCard();
        updateEntity(card, request);
        return card;
    }

    public void updateEntity(LoyaltyCard card, LoyaltyCardRequest request) {
        card.setStoreName(request.storeName().trim());
        card.setCardNumber(request.cardNumber().trim());
        card.setBarcodeFormat(request.barcodeFormat());
        card.setCardHolderName(trimToNull(request.cardHolderName()));
        card.setColorHex(trimToNull(request.colorHex()));
        card.setNotes(trimToNull(request.notes()));
    }

    public LoyaltyCardResponse toResponse(LoyaltyCard card) {
        return new LoyaltyCardResponse(
                card.getId(),
                card.getStoreName(),
                card.getCardNumber(),
                card.getBarcodeFormat(),
                card.getCardHolderName(),
                card.getColorHex(),
                card.getNotes(),
                card.getCreatedAt(),
                card.getUpdatedAt());
    }

    private static String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
