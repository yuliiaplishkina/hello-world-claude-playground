package com.example.helloworld;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, World!";
        }
        return "Hello, %s!".formatted(name);
    }
}
