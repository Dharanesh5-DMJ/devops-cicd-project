package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {

    @Test
    public void testApplicationMessage() {

        String message = "Welcome to DevOps CI/CD Project!";

        assertTrue(message.contains("DevOps"));

    }
}
