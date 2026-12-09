package com.example.rag_assistant.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentChunkingService {

    public List<Document> splitDocument(List<Document> documents, String documentId, String filename) {
        if(documents == null || documents.isEmpty()){
            throw new IllegalArgumentException("illegal argument");
        }

        for(Document d : documents){
            d.getMetadata().put("source", filename);
            d.getMetadata().put("documentId", documentId);
        }

        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .withChunkOverlap(100)
                .build();

        List<Document> chunks = splitter.apply(documents);

        for(int i = 0; i < chunks.size(); i++){
            chunks.get(i).getMetadata().put("chunkIndex", i);
        }

        return chunks;
    }
}
