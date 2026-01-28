package com.example;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void main_shouldPrintJsonWithExpectedFields() {
        String output = runMainAndCaptureStdout();

        // Estrutura mínima esperada
        assertTrue(output.contains("\"timestamp\":"), "Should contain timestamp field");
        assertTrue(output.contains("\"product\":"), "Should contain product object");
        assertTrue(output.contains("\"id\": 1"), "Should contain id 1");
        assertTrue(output.contains("\"name\": \"TasteTrip Burger\""), "Should contain product name");
        assertTrue(output.contains("\"price\": 149.90"), "Should contain product price");
        assertTrue(output.contains("\"category\": \"STANDARD\""), "Should classify as STANDARD");
    }

    @Test
    void main_shouldPrintValidJsonBracesStructure() {
        String output = runMainAndCaptureStdout().trim();

        // Check simples de “parece JSON” (sem depender de libs externas)
        assertTrue(output.startsWith("{"), "Output should start with '{'");
        assertTrue(output.endsWith("}"), "Output should end with '}'");

        // Pelo menos duas chaves de abertura: root e product
        long openBraces = output.chars().filter(ch -> ch == '{').count();
        long closeBraces = output.chars().filter(ch -> ch == '}').count();
        assertEquals(openBraces, closeBraces, "Braces should be balanced");
        assertTrue(openBraces >= 2, "Should contain nested object braces");
    }

    private static String runMainAndCaptureStdout() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(baos, true, StandardCharsets.UTF_8));
            App.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        return baos.toString(StandardCharsets.UTF_8);
    }
}
