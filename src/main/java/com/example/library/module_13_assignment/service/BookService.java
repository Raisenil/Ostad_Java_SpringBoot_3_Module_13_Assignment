package com.example.library.module_13_assignment.service;

import com.example.library.module_13_assignment.dto.PublicationSummaryDTO;
import com.example.library.module_13_assignment.entity.Book;
import com.example.library.module_13_assignment.entity.Genre;
import com.example.library.module_13_assignment.exception.BookNotFoundException;
import com.example.library.module_13_assignment.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book addBook(Book book) {
        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book book = getBookById(id);

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPublication(updatedBook.getPublication());
        book.setPublicationYear(updatedBook.getPublicationYear());
        book.setAvailableCopies(updatedBook.getAvailableCopies());
        book.setGenre(updatedBook.getGenre());

        return repository.save(book);
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        repository.delete(book);
    }

    public List<Book> findByAuthor(String author) {
        return repository.findByAuthor(author);
    }

    public List<Book> findByGenre(Genre genre) {
        return repository.findByGenre(genre);
    }

    public List<Book> findByPublication(String publication) {
        return repository.findByPublication(publication);
    }

    public PublicationSummaryDTO getPublicationSummary(String publication) {
        List<Book> books = repository.findByPublication(publication);

        long totalBooks = books.size();
        int totalCopies = books.stream()
                .mapToInt(Book::getAvailableCopies)
                .sum();

        return new PublicationSummaryDTO(totalBooks, totalCopies);
    }

    public long getTotalByGenre(Genre genre) {
        return repository.countByGenre(genre);
    }
}
