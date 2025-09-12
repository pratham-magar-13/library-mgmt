package com.jackdaw.librarymgmt.repositories;

import com.jackdaw.librarymgmt.entities.Author;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author,Integer> {
    List<Author> findByNameContainingIgnoreCase(String name, Limit limit);

    List<Author> findByNameContainingIgnoreCase(String name);

    List<Author> id(Long id);

    List<Author> id(Long id);
}
