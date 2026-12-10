package com.example.rag_assistant.controllers;

import com.example.rag_assistant.dto.IngestionResponse;
import com.example.rag_assistant.dto.StoredFile;
import com.example.rag_assistant.dto.UploadResponse;
import com.example.rag_assistant.services.DocumentIngestionService;
import com.example.rag_assistant.services.DocumentUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentIngestionService documentIngestionService;

    @Autowired
    public DocumentController(DocumentIngestionService documentIngestionService){
        this.documentIngestionService = documentIngestionService;
    };

    @PostMapping("/upload")
    public ResponseEntity uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        IngestionResponse uploadedFile = documentIngestionService.ingest(file);

        return ResponseEntity.status(HttpStatus.CREATED).body(uploadedFile);
    }

}
