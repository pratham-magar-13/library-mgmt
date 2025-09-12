package com.jackdaw.librarymgmt.controller;

import com.jackdaw.librarymgmt.entities.Book;
import com.jackdaw.librarymgmt.services.BookServices;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookServices bookServices;

    public BookController(BookServices bookServices) {
        this.bookServices = bookServices;
    }

    @GetMapping
    public List<Book> getAll(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Integer year
    ) {
        return bookServices.getAllBooks(title, author, year);
    }

    @GetMapping("/{id}")
    public Book getOne(@PathVariable Long id) {
        return bookServices.getBookById(id);
    }

    @PostMapping
    public Book create(@Valid @RequestBody Book book) {
        return bookServices.createBook(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody Book book) {
        return bookServices.updateBook(id, book);
    }
}
