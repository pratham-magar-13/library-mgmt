package com.jackdaw.librarymgmt.repositories;

import com.jackdaw.librarymgmt.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
