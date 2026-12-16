CREATE TABLE loyalty_cards (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    store_name       VARCHAR(100) NOT NULL,
    card_number      VARCHAR(255) NOT NULL,
    barcode_format   VARCHAR(30)  NOT NULL,
    card_holder_name VARCHAR(100),
    color_hex        VARCHAR(7),
    notes            VARCHAR(500),
    created_at       DATETIME(6)  NOT NULL,
    updated_at       DATETIME(6)  NOT NULL,
    PRIMARY KEY (id)
);

CREATE INDEX idx_loyalty_cards_store_name ON loyalty_cards (store_name);
