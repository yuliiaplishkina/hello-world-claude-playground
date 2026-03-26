package com.example.helloworld;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;

class InfoServiceTest {

    private InfoService service;

    @BeforeEach
    void setUp() {
        service = new InfoService();
    }

    @Test
    @DisplayName("getCurrentDateTime() returns a non-null, non-blank string")
    void getCurrentDateTime_returnsNonBlankString() {
        assertThat(service.getCurrentDateTime()).isNotBlank();
    }

    @Test
    @DisplayName("getCurrentDateTime() returns value matching expected date/time format")
    void getCurrentDateTime_returnsCorrectFormat() {
        String result = service.getCurrentDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime.parse(result, formatter); // throws if format doesn't match
    }

    @Test
    @DisplayName("getCurrentDateTime() returns a date/time close to now")
    void getCurrentDateTime_returnsCurrentTime() {
        LocalDateTime before = LocalDateTime.now().minusSeconds(1);
        LocalDateTime result = LocalDateTime.parse(
                service.getCurrentDateTime(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        LocalDateTime after = LocalDateTime.now().plusSeconds(1);

        assertThat(result).isAfterOrEqualTo(before).isBeforeOrEqualTo(after);
    }
}
