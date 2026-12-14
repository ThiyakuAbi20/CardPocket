package com.cardpocket.card.dto;

import com.cardpocket.card.BarcodeFormat;
import com.cardpocket.card.LoyaltyCard;

import java.time.Instant;

public record LoyaltyCardResponse(
        Long id,
        String storeName,
        String cardNumber,
        BarcodeFormat barcodeFormat,
        String cardHolderName,
        String colorHex,
        String notes,
        Instant createdAt,
        Instant updatedAt
) {
    public static LoyaltyCardResponse from(LoyaltyCard card) {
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
}
