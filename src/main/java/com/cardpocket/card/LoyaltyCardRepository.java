package com.cardpocket.card;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoyaltyCardRepository extends JpaRepository<LoyaltyCard, Long> {

    List<LoyaltyCard> findAllByOrderByStoreNameAsc();
}
