package com.example.aidocumentanalyzer.model;

import jakarta.persistence.*;

@Entity
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Column(length = 10000)
    private String summary;

    public Document() {}

    public Document(String fileName, String summary) {
        this.fileName = fileName;
        this.summary = summary;
    }

    public Long getId() { return id; }

    public String getFileName() { return fileName; }

    public String getSummary() { return summary; }

    public void setFileName(String fileName) { this.fileName = fileName; }

    public void setSummary(String summary) { this.summary = summary; }
}