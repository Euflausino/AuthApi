package com.euflausino.securityapi.application.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenerateCodeServiceTest {

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    @Test
    void generate_WithLengthZero_ShouldReturnEmptyString() {
        String result = GenerateCodeService.generate(0);
        assertEquals("", result);
    }

    @Test
    void generate_WithPositiveLength_ShouldReturnStringOfCorrectLength() {
        int length = 10;
        String result = GenerateCodeService.generate(length);
        assertEquals(length, result.length());
    }

    @Test
    void generate_ShouldReturnStringContainingOnlyValidCharacters() {
        int length = 20;
        String result = GenerateCodeService.generate(length);
        for (char c : result.toCharArray()) {
            assertTrue(CHARS.contains(String.valueOf(c)), "Character '" + c + "' is not in valid chars");
        }
    }

    @Test
    void generate_ShouldReturnDifferentStringsOnMultipleCalls() {
        int length = 5;
        String result1 = GenerateCodeService.generate(length);
        String result2 = GenerateCodeService.generate(length);
        // Note: This test might occasionally fail due to randomness, but it's very unlikely
        assertNotEquals(result1, result2, "Generated strings should be different due to randomness");
    }

    @Test
    void generate_WithLargeLength_ShouldWork() {
        int length = 100;
        String result = GenerateCodeService.generate(length);
        assertEquals(length, result.length());
        for (char c : result.toCharArray()) {
            assertTrue(CHARS.contains(String.valueOf(c)));
        }
    }
}
