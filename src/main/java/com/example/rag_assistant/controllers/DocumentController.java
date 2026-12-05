package com.example.rag_assistant.controllers;

import com.example.rag_assistant.dto.StoredFile;
import com.example.rag_assistant.dto.UploadResponse;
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

    private final DocumentUploadService documentUploadService;

    @Autowired
    public DocumentController(DocumentUploadService documentUploadService){
        this.documentUploadService = documentUploadService;
    };

    @PostMapping("/upload")
    public ResponseEntity uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        StoredFile uploadedFile = documentUploadService.upload(file);
        UploadResponse uploadResponse = new UploadResponse(uploadedFile.originalFileName(), "uploaded");

        return ResponseEntity.status(HttpStatus.CREATED).body(uploadResponse);
    }

}
