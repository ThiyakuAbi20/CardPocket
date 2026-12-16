package com.cardpocket;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class CardpocketBackendApplicationTests {

    /** Also proves the Flyway migrations match the JPA entities (ddl-auto: validate). */
    @Test
    void contextLoads() {
    }
}
