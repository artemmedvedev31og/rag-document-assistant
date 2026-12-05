package com.example.rag_assistant.services;

import com.example.rag_assistant.dto.StoredFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class DocumentUploadService {

    private static final long MAX_FILE_SIZE = 1024 * 1024 * 10;
    private static final Set<String> EXTENSIONS = Set.of("pdf", "txt");

    public StoredFile upload(MultipartFile file) throws IOException {
        validateFile(file);

        String fileName = file.getOriginalFilename();
        String extension = getExtension(fileName);

        Path directory = createDirectory();
        String storedFilename = generateFileName(extension);

        Path storedPath = saveFile(file, directory, storedFilename);

        return new StoredFile(fileName, storedFilename, storedPath, file.getSize());
    }

    private void validateFile(MultipartFile file){
        if(file.isEmpty()){
            throw new IllegalArgumentException("File is empty");
        }

        if(file.getSize() > MAX_FILE_SIZE){
            throw new IllegalArgumentException("Wrong file size");
        }

        String extension = getExtension(file.getOriginalFilename());

        if(!EXTENSIONS.contains(extension)){
            throw new IllegalArgumentException("Wrong extension");
        }
    }

    private String getExtension(String filename){
        if(filename == null || filename.isBlank()){
            throw new IllegalArgumentException("Filename is empty");
        }

        int dotIndex = filename.lastIndexOf('.');

        if(dotIndex <= 0 || dotIndex == filename.length() - 1){
            throw new IllegalArgumentException("File extension is empty");
        }

        return filename.substring(dotIndex + 1).toLowerCase(Locale.ROOT);

    }

    private Path createDirectory() throws IOException {
        Path path = Files.createDirectories(Path.of("uploads"));
        return path;
    }

    private String generateFileName(String extension){
        return UUID.randomUUID().toString() + "." + extension;
    }

    private Path saveFile(MultipartFile file, Path directory, String storedFilename) throws IOException {
        Path savePath = directory.resolve(storedFilename);
        try(InputStream inputStream = file.getInputStream()){
            Files.copy(inputStream, savePath);
        }
        return savePath;
    }
}
