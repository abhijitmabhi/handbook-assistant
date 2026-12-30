package com.ama.handbookassistant.config;

import org.springframework.ai.document.DocumentTransformer;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChunkingConfig {
    @Bean
    public DocumentTransformer documentSplitter() {
        return TokenTextSplitter.builder()
                .withChunkSize(500)
                .withChunkOverlap(50)
                .build();
    }
}
