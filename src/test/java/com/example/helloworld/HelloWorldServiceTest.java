package com.example.helloworld;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HelloWorldServiceTest {

    private HelloWorldService service;

    @BeforeEach
    void setUp() {
        service = new HelloWorldService();
    }

    @Test
    @DisplayName("greet() with no name returns 'Hello, World!'")
    void greet_noName_returnsHelloWorld() {
        assertThat(service.greet(null)).isEqualTo("Hello, World!");
    }

    @Test
    @DisplayName("greet() with blank name returns 'Hello, World!'")
    void greet_blankName_returnsHelloWorld() {
        assertThat(service.greet("   ")).isEqualTo("Hello, World!");
    }

    @Test
    @DisplayName("greet() with a name returns personalised greeting")
    void greet_withName_returnsPersonalisedGreeting() {
        assertThat(service.greet("Alice")).isEqualTo("Hello, Alice!");
    }
}
