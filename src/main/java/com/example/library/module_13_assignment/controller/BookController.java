package com.example.library.module_13_assignment.controller;

import com.example.library.module_13_assignment.dto.PublicationSummaryDTO;
import com.example.library.module_13_assignment.entity.Book;
import com.example.library.module_13_assignment.entity.Genre;
import com.example.library.module_13_assignment.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public Book addBook(@Valid @RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return service.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,
                           @Valid @RequestBody Book book) {
        return service.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
    }

    @GetMapping("/author/{authorName}")
    public List<Book> getByAuthor(@PathVariable String authorName) {
        return service.findByAuthor(authorName);
    }

    @GetMapping("/genre/{genre}")
    public List<Book> getByGenre(@PathVariable Genre genre) {
        return service.findByGenre(genre);
    }

    @GetMapping("/publication/{publication}")
    public List<Book> getByPublication(@PathVariable String publication) {
        return service.findByPublication(publication);
    }

    @GetMapping("/publication/{publication}/summary")
    public PublicationSummaryDTO getPublicationSummary(
            @PathVariable String publication) {
        return service.getPublicationSummary(publication);
    }

    @GetMapping("/genre/{genre}/total")
    public long getTotalByGenre(@PathVariable Genre genre) {
        return service.getTotalByGenre(genre);
    }
}
