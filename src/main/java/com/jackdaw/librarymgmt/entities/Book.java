package com.jackdaw.librarymgmt.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank @Size(min=1)
    private String title;

    @Pattern(regexp="\\d{10}", message="ISBN must be exactly 10 digits")
    private String isbn;

    @Min(1000) @Max(9999)
    private int publishedYear;

    @ManyToOne @JoinColumn(name="author_id")
    @JsonBackReference
    private Author author;

    private LocalDateTime createdAt = LocalDateTime.now();
}

