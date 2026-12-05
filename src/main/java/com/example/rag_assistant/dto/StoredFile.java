package com.example.rag_assistant.dto;

import java.nio.file.Path;

public record StoredFile (String originalFileName, String storedFileName, Path path, long size) {
}
