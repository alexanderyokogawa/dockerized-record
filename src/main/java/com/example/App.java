
package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

public class App {

    // Record imutável para representar o produto
    public record Product(long id, String name, BigDecimal price) {}

    public static void main(String[] args) {
        // Produto de exemplo
        Product product = new Product(
                1L,
                "TasteTrip Burger",
                new BigDecimal("149.90").setScale(2, RoundingMode.HALF_UP)
        );

        String category = classifyByPrice(product.price());

        // JSON fake usando Text Blocks + formatted
        String json = """
        {
          \"timestamp\": \"%s\",
          \"product\": {
            \"id\": %d,
            \"name\": \"%s\",
            \"price\": %s,
            \"category\": \"%s\"
          }
        }
        """.formatted(
                Instant.now(),
                product.id(),
                escapeJson(product.name()),
                product.price(),
                category
        );

        System.out.println(json);
    }

    // Classificação de preço usando switch + pattern matching (Java 21)
    private static String classifyByPrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }

        return switch (price) {
            case BigDecimal p when p.compareTo(BigDecimal.ZERO) == 0 -> "FREE";
            case BigDecimal p when p.compareTo(new BigDecimal("50.00")) < 0 -> "CHEAP";
            case BigDecimal p when p.compareTo(new BigDecimal("150.00")) < 0 -> "STANDARD";
            case BigDecimal p when p.compareTo(new BigDecimal("300.00")) < 0 -> "PREMIUM";
            default -> "LUXURY";
        };
    }

    // Escape mínimo para JSON fake (didático)
    private static String escapeJson(String value) {
        if (value == null) return "null";
        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }
}
