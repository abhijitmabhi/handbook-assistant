package com.ama.handbookassistant.service;

import com.ama.handbookassistant.config.HandbookConfig;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

@Service
public class IngestService {
    private final HandbookConfig handbookConfig;

    public IngestService(HandbookConfig handbookConfig) {
        this.handbookConfig = handbookConfig;
    }

    public int ingest() throws IOException {

        Path dirPath = handbookConfig.dir().getFile().toPath();

        try (Stream<Path> paths = Files.walk(dirPath)) {
            return (int) paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().toLowerCase().endsWith(".md"))
                    .filter(path -> !path.getFileName().toString().equalsIgnoreCase("SOURCES.md"))
                    .count();

        } catch (IOException e) {
            throw new RuntimeException("Failed to ingest handbook files", e);
        }
    }
}
