package com.example.rag_assistant.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {
    private final VectorStore vectorStore;

    public RagService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<Document> search(String question) {
        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(4)
                .build();

        return vectorStore.similaritySearch(searchRequest);
    }
}
