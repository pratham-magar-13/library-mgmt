package com.jackdaw.librarymgmt.services;

import com.jackdaw.librarymgmt.entities.Book;
import com.jackdaw.librarymgmt.repositories.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServices
{
    private final BookRepository bookRepository;

    public BookServices(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(String title, String author, Integer year) {
        if (title != null) {
            return bookRepository.findByTitleContainingIgnoreCase(title);
        } else if (author != null) {
            return bookRepository.findByAuthor_NameContainingIgnoreCase(author);
        } else if (year != null) {
            return bookRepository.findByPublishedYear(year);
        }
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id " + id));
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book newBook) {
        Book existing = bookRepository.findById(id.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id " + id));

        existing.setTitle(newBook.getTitle());
        existing.setIsbn(newBook.getIsbn());
        existing.setPublishedYear(newBook.getPublishedYear());
        existing.setAuthor(newBook.getAuthor());

        return bookRepository.save(existing);
    }
}
