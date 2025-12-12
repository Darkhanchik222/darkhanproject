package com.example.books.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Service for managing file storage operations.
 * Implements IFileStorageService interface - demonstrates polymorphism.
 */
@Service
public class FileStorageService implements IFileStorageService {

    private static final Logger logger = LoggerFactory.getLogger(FileStorageService.class);
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024; // 5MB
    private final Path uploadDir;

    public FileStorageService(@Value("${app.upload.dir:uploads}") String uploadDir) {
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        logger.info("Upload directory configured: {}", this.uploadDir);
    }

    @PostConstruct
    public void init() throws IOException {
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
            logger.info("Created upload directory: {}", uploadDir);
        }
    }

    /**
     * Store an uploaded file with validation
     */
    @Override
    public String store(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            logger.warn("Attempt to store empty file");
            return null;
        }

        // Validate file size
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IOException("File size exceeds maximum allowed size of 5MB");
        }

        String original = StringUtils.cleanPath(file.getOriginalFilename());
        
        // Validate filename
        if (original.isEmpty() || original.contains("..")) {
            throw new IOException("Invalid filename: " + original);
        }

        // Generate unique filename
        String ext = "";
        int idx = original.lastIndexOf('.');
        if (idx >= 0) ext = original.substring(idx);
        String filename = UUID.randomUUID().toString() + ext;
        
        Path target = uploadDir.resolve(filename);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        
        logger.info("Successfully stored file: {} as {}", original, filename);
        return filename;
    }

    /**
     * Load a file as a resource for serving
     */
    @Override
    public Resource loadAsResource(String filename) throws MalformedURLException {
        if (filename == null || filename.isEmpty()) {
            logger.warn("Attempt to load resource with empty filename");
            return null;
        }
        
        Path file = uploadDir.resolve(filename).normalize();
        Resource resource = new UrlResource(file.toUri());
        
        if (resource.exists() && resource.isReadable()) {
            logger.debug("Resource loaded: {}", filename);
            return resource;
        }
        
        logger.warn("Resource not found or not readable: {}", filename);
        return null;
    }
}
