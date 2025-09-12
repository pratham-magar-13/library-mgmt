package com.jackdaw.librarymgmt.services;

import com.jackdaw.librarymgmt.entities.Author;
import com.jackdaw.librarymgmt.repositories.AuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServices {
    private final AuthorRepository authorRepository;

    public AuthorServices(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> getAllAuthors(String name) {
        if (name != null && !name.isBlank()) {
            return authorRepository.findByNameContainingIgnoreCase((name));
        }
        return authorRepository.findAll();
    }

    public Author getAuthorById(Long id) {
        return authorRepository.findById(id.intValue())
                .orElseThrow(() -> new EntityNotFoundException("Author not found with id " + id));
    }

    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }
}
