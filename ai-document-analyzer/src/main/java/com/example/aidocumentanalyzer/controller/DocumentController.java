package com.example.aidocumentanalyzer.controller;

import com.example.aidocumentanalyzer.model.Document;
import com.example.aidocumentanalyzer.model.SummaryResponse;
import com.example.aidocumentanalyzer.repository.DocumentRepository;
import com.example.aidocumentanalyzer.service.DocumentAnalyzerService;
import com.example.aidocumentanalyzer.service.PdfService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/document")
public class DocumentController {

    private static final Logger logger =
            LoggerFactory.getLogger(DocumentController.class);

    @Autowired
    PdfService pdfService;

    @Autowired
    DocumentAnalyzerService analyzerService;

    @Autowired
    DocumentRepository repository;
    
    @PostMapping(value="/summarize", consumes = "multipart/form-data")
    public SummaryResponse summarize(@RequestParam("file") MultipartFile file) throws Exception {

        logger.info("Received file: {}", file.getOriginalFilename());

        String text = pdfService.extractText(file);

        String summary = analyzerService.summarizeLargeDocument(
                text,
                file.getOriginalFilename()
        );

        return new SummaryResponse(summary);
    }

    @GetMapping("/all")
    public List<Document> getAllDocuments() {

        logger.info("Fetching all stored summaries");

        return repository.findAll();
    }
}