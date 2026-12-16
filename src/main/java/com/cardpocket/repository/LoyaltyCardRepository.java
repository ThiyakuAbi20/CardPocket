package com.cardpocket.repository;

import com.cardpocket.entity.LoyaltyCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoyaltyCardRepository extends JpaRepository<LoyaltyCard, Long> {

    List<LoyaltyCard> findAllByOrderByStoreNameAsc();
}
