package com.example.books.controller;

import com.example.books.service.FileStorageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Unit tests for ImageController.
 * Tests exception handling and input validation.
 */
@ExtendWith(MockitoExtension.class)
public class ImageControllerTest {

    @Mock
    private FileStorageService storageService;

    private ImageController imageController;
    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        imageController = new ImageController(storageService);
        mockMvc = MockMvcBuilders.standaloneSetup(imageController).build();
    }

    @Test
    public void testServeImageWithValidFilename() throws Exception {
        // Arrange
        String filename = "test-image.jpg";
        Resource mockResource = new UrlResource(Paths.get("uploads", filename).toUri());
        when(storageService.loadAsResource(filename)).thenReturn(mockResource);

        // Act & Assert
        mockMvc.perform(get("/images/" + filename))
                .andExpect(status().isOk());
    }

    @Test
    public void testServeImageWithPathTraversal() throws Exception {
        // Arrange
        String filename = "../../../etc/passwd";

        // Act & Assert
        ResponseEntity<?> response = imageController.serveImage(filename);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    public void testServeImageWithEmptyFilename() throws Exception {
        // Arrange
        String filename = "";

        // Act & Assert
        ResponseEntity<?> response = imageController.serveImage(filename);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    public void testServeImageNotFound() throws Exception {
        // Arrange
        String filename = "nonexistent.jpg";
        when(storageService.loadAsResource(filename)).thenReturn(null);

        // Act & Assert
        ResponseEntity<?> response = imageController.serveImage(filename);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testServeImageWithForbiddenCharacters() throws Exception {
        // Arrange
        String[] forbiddenNames = {
            "file/../../../etc.txt",
            "file\\..\\test.jpg",
            "folder/file.jpg"
        };

        // Act & Assert
        for (String filename : forbiddenNames) {
            ResponseEntity<?> response = imageController.serveImage(filename);
            assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        }
    }
}
