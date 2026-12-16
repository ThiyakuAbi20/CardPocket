package com.cardpocket.controller;

import com.cardpocket.dto.request.LoyaltyCardRequest;
import com.cardpocket.dto.response.LoyaltyCardResponse;
import com.cardpocket.service.LoyaltyCardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** REST endpoints for loyalty cards. Handles HTTP only; all logic is in {@link LoyaltyCardService}. */
@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class LoyaltyCardController {

    private final LoyaltyCardService loyaltyCardService;

    @GetMapping
    public List<LoyaltyCardResponse> getAllCards() {
        return loyaltyCardService.getAllCards();
    }

    @GetMapping("/{id}")
    public LoyaltyCardResponse getCard(@PathVariable Long id) {
        return loyaltyCardService.getCardById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoyaltyCardResponse createCard(@Valid @RequestBody LoyaltyCardRequest request) {
        return loyaltyCardService.createCard(request);
    }

    @PutMapping("/{id}")
    public LoyaltyCardResponse updateCard(@PathVariable Long id, @Valid @RequestBody LoyaltyCardRequest request) {
        return loyaltyCardService.updateCard(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCard(@PathVariable Long id) {
        loyaltyCardService.deleteCard(id);
    }
}
