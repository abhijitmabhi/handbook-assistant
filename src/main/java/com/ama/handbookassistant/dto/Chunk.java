package com.ama.handbookassistant.dto;

public record Chunk(
        String source,
        String country,
        String heading,
        String text
) {
}
