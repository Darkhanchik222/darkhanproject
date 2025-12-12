package com.example.books.controller;

import com.example.books.entity.Book;
import com.example.books.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/library")
public class LibraryController {

    private final BookRepository bookRepository;

    public LibraryController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public String library(
            @RequestParam(value = "search", required = false, defaultValue = "") String search,
            @RequestParam(value = "genre", required = false, defaultValue = "") String genre,
            Model model) {
        
        List<Book> books;
        
        // Если есть поиск по названию или автору
        if (!search.isEmpty()) {
            books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(search, search);
        }
        // Если есть фильтр по жанру
        else if (!genre.isEmpty()) {
            books = bookRepository.findByGenreContainingIgnoreCase(genre);
        }
        // Иначе показываем все книги
        else {
            books = bookRepository.findAll();
        }

        model.addAttribute("books", books);
        model.addAttribute("searchQuery", search);
        model.addAttribute("genreFilter", genre);
        model.addAttribute("totalBooks", books.size());

        return "library";
    }
}
