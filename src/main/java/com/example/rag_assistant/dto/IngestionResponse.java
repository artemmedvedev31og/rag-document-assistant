package com.example.rag_assistant.dto;

public record IngestionResponse(String documentId, String filename, String status, int chunkCount) {}
