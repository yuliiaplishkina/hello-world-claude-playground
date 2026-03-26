package com.example.helloworld;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloWorldApplicationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("Application context loads successfully")
    void contextLoads() {
        // passes if the context starts without errors
    }

    @Test
    @DisplayName("GET /api/hello returns default greeting")
    void hello_returnsDefaultGreeting() {
        String url = "http://localhost:%d/api/hello".formatted(port);
        assertThat(restTemplate.getForObject(url, String.class))
                .isEqualTo("Hello, World!");
    }

    @Test
    @DisplayName("GET /api/hello?name=Spring returns personalised greeting")
    void hello_withName_returnsPersonalisedGreeting() {
        String url = "http://localhost:%d/api/hello?name=Spring".formatted(port);
        assertThat(restTemplate.getForObject(url, String.class))
                .isEqualTo("Hello, Spring!");
    }
}
