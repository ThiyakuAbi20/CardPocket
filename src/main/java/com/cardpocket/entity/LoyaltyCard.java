package com.cardpocket.entity;

import com.cardpocket.enums.BarcodeFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "loyalty_cards")
@Getter
@Setter
@NoArgsConstructor
public class LoyaltyCard extends BaseEntity {

    /** Store / brand the card belongs to, e.g. "Keells", "Cargills". */
    @Column(name = "store_name", nullable = false, length = 100)
    private String storeName;

    /** The value encoded in the barcode / QR code. */
    @Column(name = "card_number", nullable = false, length = 255)
    private String cardNumber;

    // Stored as VARCHAR (not a native MySQL ENUM) so new formats need no schema change.
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "barcode_format", nullable = false, length = 30)
    private BarcodeFormat barcodeFormat;

    @Column(name = "card_holder_name", length = 100)
    private String cardHolderName;

    /** Card background colour shown in the app, as #RRGGBB. */
    @Column(name = "color_hex", length = 7)
    private String colorHex;

    @Column(name = "notes", length = 500)
    private String notes;
}
