package com.jackdaw.librarymgmt.repositories;

import com.jackdaw.librarymgmt.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Integer> {
}
