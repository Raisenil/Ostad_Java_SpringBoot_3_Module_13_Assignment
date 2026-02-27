package com.example.library.module_13_assignment.repository;

import com.example.library.module_13_assignment.entity.Book;
import com.example.library.module_13_assignment.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthor(String author);

    List<Book> findByGenre(Genre genre);

    List<Book> findByPublication(String publication);

    long countByGenre(Genre genre);
}
