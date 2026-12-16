package com.cardpocket.dto.response;

import com.cardpocket.enums.BarcodeFormat;

import java.time.Instant;

/** Loyalty card as returned by the API. */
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
}
