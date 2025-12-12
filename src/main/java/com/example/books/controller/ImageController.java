package com.example.books.controller;

import com.example.books.service.FileStorageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaTypeFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class ImageController {

    private static final Logger logger = LoggerFactory.getLogger(ImageController.class);
    private final FileStorageService storageService;

    public ImageController(FileStorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<?> serveImage(@PathVariable String filename) {
        try {
            // Validation: prevent path traversal attacks
            if (filename == null || filename.isEmpty()) {
                logger.warn("Empty filename requested");
                return ResponseEntity.badRequest().body("Invalid filename: empty");
            }

            if (filename.contains("..") || filename.contains("/") || filename.contains("\\")) {
                logger.warn("Security alert: dangerous path attempted - {}", filename);
                return ResponseEntity.badRequest().body("Invalid filename: contains forbidden characters");
            }

            // Load resource from storage
            Resource res = storageService.loadAsResource(filename);

            // Check if resource exists and is readable
            if (res == null || !res.exists() || !res.isReadable()) {
                logger.info("Image not found: {}", filename);
                return ResponseEntity.notFound().build();
            }

            // Determine media type
            Optional<MediaType> mediaType = MediaTypeFactory.getMediaType(res);

            logger.debug("Serving image: {}", filename);
            return ResponseEntity.ok()
                    .contentType(mediaType.orElse(MediaType.IMAGE_JPEG))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + res.getFilename() + "\"")
                    .body(res);

        } catch (Exception e) {
            logger.error("Error serving image {}: {}", filename, e.getMessage(), e);
            return ResponseEntity.internalServerError()
                    .body("Error retrieving image: " + e.getMessage());
        }
    }
}
