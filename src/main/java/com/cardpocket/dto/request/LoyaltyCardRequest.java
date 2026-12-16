package com.cardpocket.dto.request;

import com.cardpocket.enums.BarcodeFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body of POST / PUT /api/v1/cards. */
public record LoyaltyCardRequest(
        @NotBlank @Size(max = 100) String storeName,
        @NotBlank @Size(max = 255) String cardNumber,
        @NotNull BarcodeFormat barcodeFormat,
        @Size(max = 100) String cardHolderName,
        @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "must be a colour like #1E88E5") String colorHex,
        @Size(max = 500) String notes
) {
}
