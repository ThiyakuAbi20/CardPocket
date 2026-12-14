package com.cardpocket.card;

import com.cardpocket.card.dto.LoyaltyCardRequest;
import com.cardpocket.card.dto.LoyaltyCardResponse;
import com.cardpocket.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoyaltyCardService {

    private final LoyaltyCardRepository repository;

    public List<LoyaltyCardResponse> findAll() {
        return repository.findAllByOrderByStoreNameAsc().stream()
                .map(LoyaltyCardResponse::from)
                .toList();
    }

    public LoyaltyCardResponse findById(Long id) {
        return LoyaltyCardResponse.from(getOrThrow(id));
    }

    @Transactional
    public LoyaltyCardResponse create(LoyaltyCardRequest request) {
        LoyaltyCard card = new LoyaltyCard();
        apply(card, request);
        return LoyaltyCardResponse.from(repository.save(card));
    }

    @Transactional
    public LoyaltyCardResponse update(Long id, LoyaltyCardRequest request) {
        LoyaltyCard card = getOrThrow(id);
        apply(card, request);
        return LoyaltyCardResponse.from(repository.saveAndFlush(card));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    private LoyaltyCard getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loyalty card " + id + " not found"));
    }

    private static void apply(LoyaltyCard card, LoyaltyCardRequest request) {
        card.setStoreName(request.storeName().trim());
        card.setCardNumber(request.cardNumber().trim());
        card.setBarcodeFormat(request.barcodeFormat());
        card.setCardHolderName(request.cardHolderName());
        card.setColorHex(request.colorHex());
        card.setNotes(request.notes());
    }
}
