package com.example.books.entity;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

/**
 * Book entity class.
 * Demonstrates OOP: inherits from BaseEntity
 */
@Entity
@Table(name = "books")
public class Book extends BaseEntity {
    
    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Author is required")
    @Column(nullable = false)
    private String author;
    
    private String genre;
    
    @Column(name = "publication_year")
    private Integer publicationYear;
    
    @Column(length = 1000)
    private String description;
    
    @Column(name = "cover_image_filename")
    private String coverImageFilename;
    
    @Column(name = "availability_status", nullable = false)
    private Boolean availabilityStatus = true;
    
    public Book() {
    }
    
    public Book(String title, String author, String genre, Integer publicationYear, String description) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.description = description;
        this.availabilityStatus = true;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Integer getPublicationYear() {
        return publicationYear;
    }
    
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCoverImageFilename() {
        return coverImageFilename;
    }

    public void setCoverImageFilename(String coverImageFilename) {
        this.coverImageFilename = coverImageFilename;
    }
    
    public Boolean getAvailabilityStatus() {
        return availabilityStatus;
    }
    
    public void setAvailabilityStatus(Boolean availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}

