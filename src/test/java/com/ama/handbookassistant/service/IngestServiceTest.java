package com.ama.handbookassistant.service;

import com.ama.handbookassistant.config.HandbookConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.FileSystemResource;

import java.io.IOException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class IngestServiceTest {
    private IngestService underTest;

    @BeforeEach
    void setUp() {
        HandbookConfig handbookConfig = new HandbookConfig(new FileSystemResource("data/handbook"));
        underTest = new IngestService(handbookConfig);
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