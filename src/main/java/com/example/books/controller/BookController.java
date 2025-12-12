package com.example.books.controller;

import com.example.books.entity.Book;
import com.example.books.service.BookService;
import com.example.books.service.FileStorageService;
import org.springframework.web.multipart.MultipartFile;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    
    private final BookService bookService;
    private final FileStorageService fileStorageService;

    @Autowired
    public BookController(BookService bookService, FileStorageService fileStorageService) {
        this.bookService = bookService;
        this.fileStorageService = fileStorageService;
    }
    
    @GetMapping("/")
    public String listBooks(Model model, @RequestParam(required = false) String query) {
        List<Book> books;
        if (query != null && !query.trim().isEmpty()) {
            books = bookService.searchBooks(query);
            model.addAttribute("searchQuery", query);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        model.addAttribute("book", new Book());
        return "books";
    }
    
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute Book book, BindingResult result,
                          @RequestParam(value = "coverFile", required = false) MultipartFile coverFile,
                          Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookService.getAllBooks());
            return "books";
        }

        try {
            if (coverFile != null && !coverFile.isEmpty()) {
                String filename = fileStorageService.store(coverFile);
                book.setCoverImageFilename(filename);
            }
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("success", "Book added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error saving book: " + e.getMessage());
        }
        return "redirect:/books/";
    }
    
    @GetMapping("/search")
    public String searchBooks(@RequestParam String query, Model model) {
        List<Book> books = bookService.searchBooks(query);
        model.addAttribute("books", books);
        model.addAttribute("book", new Book());
        model.addAttribute("searchQuery", query);
        return "books";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteBook(id);
            redirectAttributes.addFlashAttribute("success", "Book deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting book: " + e.getMessage());
        }
        return "redirect:/books/";
    }
    
    @GetMapping("/toggle/{id}")
    public String toggleAvailability(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.toggleAvailability(id);
            String status = book.getAvailabilityStatus() ? "Available" : "Borrowed";
            redirectAttributes.addFlashAttribute("success", 
                "Book status changed to: " + status);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error toggling status: " + e.getMessage());
        }
        return "redirect:/books/";
    }
}

