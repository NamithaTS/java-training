package com.example.aidocumentanalyzer.repository;

import com.example.aidocumentanalyzer.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}