package com.jackdaw.librarymgmt.controller;

import com.jackdaw.librarymgmt.entities.Author;
import com.jackdaw.librarymgmt.services.AuthorServices;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    private final AuthorServices authorServices;

    public AuthorController(AuthorServices authorServices) {
        this.authorServices=authorServices;
    }

    @GetMapping
    public List<Author> getAll(@RequestParam(required = false) String name) {
        return authorServices.getAllAuthors(name);
    }

    @GetMapping("/{id}")
    public Author getOne(@PathVariable Long id) {
        return authorServices.getAuthorById(id);
    }

    @PostMapping("/create")
    public Author create(@Valid @RequestBody Author author) {
        return authorServices.createAuthor(author);
    }
}
