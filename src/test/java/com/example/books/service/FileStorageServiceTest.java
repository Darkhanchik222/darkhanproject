package com.example.books.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.core.io.Resource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for FileStorageService.
 * Tests file storage, validation, and resource loading.
 */
public class FileStorageServiceTest {

    private FileStorageService fileStorageService;

    @TempDir
    Path tempDir;

    @BeforeEach
    public void setUp() {
        fileStorageService = new FileStorageService(tempDir.toString());
        try {
            fileStorageService.init();
        } catch (IOException e) {
            fail("Failed to initialize service: " + e.getMessage());
        }
    }

    @Test
    public void testStoreValidFile() throws IOException {
        // Arrange
        MultipartFile file = new MockMultipartFile("test.jpg", "test.jpg", "image/jpeg", "test content".getBytes());

        // Act
        String filename = fileStorageService.store(file);

        // Assert
        assertNotNull(filename);
        assertTrue(filename.endsWith(".jpg"));
        Path storedFile = tempDir.resolve(filename);
        assertTrue(Files.exists(storedFile));
    }

    @Test
    public void testStoreEmptyFile() throws IOException {
        // Arrange
        MultipartFile emptyFile = new MockMultipartFile("empty.jpg", "empty.jpg", "image/jpeg", new byte[0]);

        // Act
        String filename = fileStorageService.store(emptyFile);

        // Assert
        assertNull(filename);
    }

    @Test
    public void testStoreNullFile() throws IOException {
        // Act & Assert
        assertNull(fileStorageService.store(null));
    }

    @Test
    public void testStoreFileSizeExceeded() {
        // Arrange - Create a file larger than 5MB
        byte[] largeData = new byte[6 * 1024 * 1024 + 1]; // 6MB + 1 byte
        MultipartFile largeFile = new MockMultipartFile("large.jpg", "large.jpg", "image/jpeg", largeData);

        // Act & Assert
        assertThrows(IOException.class, () -> fileStorageService.store(largeFile));
    }

    @Test
    public void testLoadAsResourceValidFile() throws IOException {
        // Arrange
        String filename = "test.jpg";
        Path filePath = tempDir.resolve(filename);
        Files.write(filePath, "test content".getBytes());

        // Act
        Resource resource = fileStorageService.loadAsResource(filename);

        // Assert
        assertNotNull(resource);
        assertTrue(resource.exists());
    }

    @Test
    public void testLoadAsResourceNonExistent() throws IOException {
        // Act
        Resource resource = fileStorageService.loadAsResource("nonexistent.jpg");

        // Assert
        assertNull(resource);
    }

    @Test
    public void testLoadAsResourceNullFilename() throws IOException {
        // Act
        Resource resource = fileStorageService.loadAsResource(null);

        // Assert
        assertNull(resource);
    }
}
