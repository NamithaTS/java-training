package com.example.aidocumentanalyzer.service;

import com.example.aidocumentanalyzer.model.Document;
import com.example.aidocumentanalyzer.repository.DocumentRepository;
import com.example.aidocumentanalyzer.util.TextChunker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentAnalyzerService {

    private static final Logger logger =
            LoggerFactory.getLogger(DocumentAnalyzerService.class);

    @Autowired
    OpenAIService openAIService;

    @Autowired
    DocumentRepository repository;

    public String summarizeLargeDocument(String text, String fileName) throws Exception {

        logger.info("Starting document summarization for file: {}", fileName);

        List<String> chunks = TextChunker.splitText(text, 3000);

        StringBuilder finalSummary = new StringBuilder();

        for (String chunk : chunks) {

            logger.info("Sending chunk to OpenAI");

            String summary = openAIService.summarize(chunk);

            finalSummary.append(summary).append("\n");
        }

        logger.info("Saving summary to database");

        Document document = new Document(fileName, finalSummary.toString());

        repository.save(document);

        return finalSummary.toString();
    }
}