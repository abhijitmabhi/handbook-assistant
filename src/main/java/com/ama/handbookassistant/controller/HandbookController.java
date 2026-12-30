package com.ama.handbookassistant.controller;

import com.ama.handbookassistant.service.IngestService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/handbook")
public class HandbookController {
    private final IngestService ingestService;

    public HandbookController(IngestService ingestService) {
        this.ingestService = ingestService;
    }

    @PostMapping("/ingest")
    public int ingest() throws IOException {
        return ingestService.ingest();
    }
}
