package com.ama.handbookassistant.service;

import com.ama.handbookassistant.config.ChunkingConfig;
import com.ama.handbookassistant.config.HandbookConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;

import java.io.IOException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@ExtendWith(MockitoExtension.class)
class IngestServiceTest {
    private HandbookConfig handbookConfig;

    @Mock
    private VectorStore  vectorStore;

    private IngestService underTest;

    @BeforeEach
    void setUp() {
        handbookConfig = new HandbookConfig(new FileSystemResource("data/handbook"));
        underTest = new IngestService(handbookConfig, vectorStore, new ChunkingConfig());
    }

    @Test
    void shouldLoadAllFiles() throws IOException {
        // Given

        // When
        int result = underTest.ingest();

        // Then
        assertThat(result).isEqualTo(20);
    }

}