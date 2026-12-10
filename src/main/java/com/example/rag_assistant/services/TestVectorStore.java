package com.example.rag_assistant.services;

import com.example.rag_assistant.services.RagService;
import org.springframework.ai.document.Document;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestVectorStore implements CommandLineRunner {

    private final RagService ragService;

    public TestVectorStore(RagService ragService) {
        this.ragService = ragService;
    }

    @Override
    public void run(String... args) {
        List<Document> results = ragService.search("Как создать дочерний класс в Java");

        results.forEach(doc -> System.out.println(
                "Найдено (score: " + doc.getScore() + "): " + doc.getText() + "\n" + doc.getMetadata()
        ));
    }
}
