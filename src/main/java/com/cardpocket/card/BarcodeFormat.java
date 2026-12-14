package com.cardpocket.card;

/** Barcode symbologies the mobile app can render. Keep in sync with mobile/lib/models/loyalty_card.dart. */
public enum BarcodeFormat {
    QR_CODE,
    CODE_128,
    CODE_39,
    EAN_13,
    EAN_8,
    UPC_A,
    PDF_417,
    AZTEC,
    DATA_MATRIX
}
