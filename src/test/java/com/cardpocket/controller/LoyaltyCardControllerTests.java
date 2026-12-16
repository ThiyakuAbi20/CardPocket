package com.cardpocket.controller;

import com.cardpocket.repository.LoyaltyCardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LoyaltyCardControllerTests {

    private static final String CARDS_URL = "/api/v1/cards";
    private static final String VALID_CARD = """
            {"storeName":"Keells","cardNumber":"1234567890128","barcodeFormat":"EAN_13","colorHex":"#1E88E5"}
            """;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private LoyaltyCardRepository loyaltyCardRepository;

    @BeforeEach
    void clearDatabase() {
        loyaltyCardRepository.deleteAll();
    }

    @Test
    void createCard_returnsCreatedCard() throws Exception {
        postCard(VALID_CARD)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.storeName").value("Keells"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getAllCards_returnsCardsSortedByStoreName() throws Exception {
        postCard(VALID_CARD);
        postCard("""
                {"storeName":"Arpico","cardNumber":"A-1","barcodeFormat":"QR_CODE"}
                """);

        mockMvc.perform(get(CARDS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].storeName").value("Arpico"))
                .andExpect(jsonPath("$[1].storeName").value("Keells"));
    }

    @Test
    void updateCard_changesFields() throws Exception {
        long id = createCardAndGetId();

        mockMvc.perform(put(CARDS_URL + "/" + id).contentType(MediaType.APPLICATION_JSON).content("""
                        {"storeName":"Keells Super","cardNumber":"999","barcodeFormat":"CODE_128"}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.storeName").value("Keells Super"))
                .andExpect(jsonPath("$.barcodeFormat").value("CODE_128"));
    }

    @Test
    void deleteCard_removesCard() throws Exception {
        long id = createCardAndGetId();

        mockMvc.perform(delete(CARDS_URL + "/" + id)).andExpect(status().isNoContent());
        mockMvc.perform(get(CARDS_URL + "/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void createCard_withMissingFields_returnsValidationErrors() throws Exception {
        postCard("{\"storeName\":\"\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.storeName").exists())
                .andExpect(jsonPath("$.errors.cardNumber").exists())
                .andExpect(jsonPath("$.errors.barcodeFormat").exists());
    }

    @Test
    void createCard_withUnknownBarcodeFormat_returnsBadRequest() throws Exception {
        postCard("{\"storeName\":\"X\",\"cardNumber\":\"1\",\"barcodeFormat\":\"NOPE\"}")
                .andExpect(status().isBadRequest());
    }

    @Test
    void getCard_withUnknownId_returnsNotFound() throws Exception {
        mockMvc.perform(get(CARDS_URL + "/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Loyalty card 999999 not found"));
    }

    private ResultActions postCard(String json) throws Exception {
        return mockMvc.perform(post(CARDS_URL).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private long createCardAndGetId() throws Exception {
        postCard(VALID_CARD).andExpect(status().isCreated());
        return loyaltyCardRepository.findAll().getFirst().getId();
    }
}
