package com.cardpocket.card;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LoyaltyCardControllerTests {

    @Autowired
    MockMvc mvc;

    @Test
    void createsAndFetchesCard() throws Exception {
        String body = """
                {"storeName":"Keells","cardNumber":"1234567890128","barcodeFormat":"EAN_13","colorHex":"#1E88E5"}
                """;
        mvc.perform(post("/api/v1/cards").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.storeName").value("Keells"));

        mvc.perform(get("/api/v1/cards"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cardNumber").value("1234567890128"));
    }

    @Test
    void rejectsInvalidCard() throws Exception {
        mvc.perform(post("/api/v1/cards").contentType(MediaType.APPLICATION_JSON).content("{\"storeName\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.storeName").exists())
                .andExpect(jsonPath("$.errors.barcodeFormat").exists());
    }

    @Test
    void returns404ForMissingCard() throws Exception {
        mvc.perform(get("/api/v1/cards/999999")).andExpect(status().isNotFound());
    }
}
