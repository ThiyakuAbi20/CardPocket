package com.cardpocket.card;

import com.cardpocket.card.dto.LoyaltyCardRequest;
import com.cardpocket.card.dto.LoyaltyCardResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class LoyaltyCardController {

    private final LoyaltyCardService service;

    @GetMapping
    public List<LoyaltyCardResponse> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LoyaltyCardResponse get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoyaltyCardResponse create(@Valid @RequestBody LoyaltyCardRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public LoyaltyCardResponse update(@PathVariable Long id, @Valid @RequestBody LoyaltyCardRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
