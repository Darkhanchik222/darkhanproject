package com.example.books.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;

/**
 * Interface for file storage operations.
 * Demonstrates abstraction principle - hides implementation details.
 */
public interface IFileStorageService {
    /**
     * Store an uploaded file
     * @param file the multipart file to store
     * @return the filename of stored file
     * @throws IOException if storage fails
     */
    String store(MultipartFile file) throws IOException;

    /**
     * Load a file as a resource
     * @param filename the name of the file to load
     * @return the resource object
     * @throws MalformedURLException if URL is malformed
     */
    Resource loadAsResource(String filename) throws MalformedURLException;
}
