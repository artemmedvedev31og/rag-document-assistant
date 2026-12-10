package com.example.rag_assistant.services;

import com.example.rag_assistant.dto.IngestionResponse;
import com.example.rag_assistant.dto.StoredFile;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentIngestionService {
    private final DocumentParserService parserService;
    private final DocumentUploadService uploadService;
    private final DocumentChunkingService chunkingService;
    private final VectorStore vectorStore;

    public DocumentIngestionService(DocumentParserService parserService, DocumentUploadService uploadService, DocumentChunkingService chunkingService, VectorStore vectorStore) {
        this.parserService = parserService;
        this.uploadService = uploadService;
        this.chunkingService = chunkingService;
        this.vectorStore = vectorStore;
    }

    public IngestionResponse ingest(MultipartFile file) throws IOException {
        StoredFile storedFile = uploadService.upload(file);

        UUID documentId = UUID.randomUUID();
        List<Document> documents = parserService.extractDocuments(storedFile.path());

        List<Document> chunks = chunkingService.splitDocument(documents, documentId.toString(), storedFile.originalFileName());
        vectorStore.add(chunks);

        return new IngestionResponse(documentId.toString(), storedFile.originalFileName(), "indexed", chunks.size());
    }
}
