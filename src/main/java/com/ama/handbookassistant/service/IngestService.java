package com.ama.handbookassistant.service;

import com.ama.handbookassistant.config.ChunkingConfig;
import com.ama.handbookassistant.config.HandbookConfig;
import org.jspecify.annotations.NonNull;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

@Service
public class IngestService {
    private final HandbookConfig handbookConfig;
    private final VectorStore vectorStore;
    private final ChunkingConfig chunkingConfig;

    public IngestService(HandbookConfig handbookConfig, VectorStore vectorStore, ChunkingConfig chunkingConfig) {
        this.handbookConfig = handbookConfig;
        this.vectorStore = vectorStore;
        this.chunkingConfig = chunkingConfig;
    }


    public int ingest() throws IOException {

        List<Path> paths = listHandbookFiles();

        for (Path path : paths) {
            String source = path.getFileName().toString();
            String country = "DE";

            List<Document> chunks = toChunk(path, source, country);

            vectorStore.add(chunks);
        }

        return 20;
    }

    private @NonNull List<Document> toChunk(Path path, String source, String country) {
        MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                .withHorizontalRuleCreateDocument(true)
                .withIncludeCodeBlock(false)
                .withIncludeBlockquote(false)
                .withAdditionalMetadata(
                        "source", source
                ).withAdditionalMetadata(
                        "country", country
                )
                .build();

        List<Document> documents = new MarkdownDocumentReader(new FileSystemResource(path), config).get();

        List<Document> useful = documents.stream()
                .filter(doc -> doc.getText() != null && !doc.getText().isBlank())
                .map(IngestService::withTitleInText)
                .toList();

        return chunkingConfig.documentSplitter().apply(useful);
    }

    private static Document withTitleInText(Document document) {
        Object title = document.getMetadata().get("title");
        if (title != null) {
            document = new Document(title + "\n" + document.getText(), document.getMetadata());
        }
        return document;
    }

    private List<Path> listHandbookFiles() throws IOException {
        Path dirPath = handbookConfig.dir().getFile().toPath();

        try (Stream<Path> paths = Files.walk(dirPath)) {

            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().toLowerCase(Locale.ROOT).endsWith(".md"))
                    .filter(path -> !path.getFileName().toString().equalsIgnoreCase("SOURCES.md"))
                    .sorted()
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException("Failed to ingest handbook files", e);
        }
    }
}
