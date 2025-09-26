package com.vemucollege.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Service
public class StorageService {

    private final Path storageLocation = Paths.get("uploads");

    public StorageService() {
        try {
            Files.createDirectories(storageLocation);
        } catch (Exception e) {
            throw new RuntimeException("Could not create upload directory!", e);
        }
    }

    public void store(MultipartFile file) {
        try {
            Path destination = storageLocation.resolve(
                    Paths.get(file.getOriginalFilename())).normalize().toAbsolutePath();

            if (!destination.getParent().equals(storageLocation.toAbsolutePath())) {
                throw new RuntimeException("Cannot store file outside current directory.");
            }

            Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file.", e);
        }
    }

    public Path load(String filename) {
        return storageLocation.resolve(filename);
    }
}
