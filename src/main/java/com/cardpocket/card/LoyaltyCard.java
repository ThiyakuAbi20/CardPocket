package com.cardpocket.card;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "loyalty_cards")
@Getter
@Setter
@NoArgsConstructor
public class LoyaltyCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Store / brand the card belongs to, e.g. "Keells", "Cargills". */
    @Column(nullable = false, length = 100)
    private String storeName;

    /** The value encoded in the barcode / QR code. */
    @Column(nullable = false, length = 255)
    private String cardNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private BarcodeFormat barcodeFormat;

    @Column(length = 100)
    private String cardHolderName;

    /** Card background colour shown in the app, as #RRGGBB. */
    @Column(length = 7)
    private String colorHex;

    @Column(length = 500)
    private String notes;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;
}
