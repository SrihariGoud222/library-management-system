package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Book saveBook(Book book) {
        return repo.save(book);
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }

    public Book issueBook(Long id) {
        Book book = repo.findById(id).orElseThrow();
        book.setIssued(true);
        return repo.save(book);
    }

    public Book returnBook(Long id) {
        Book book = repo.findById(id).orElseThrow();
        book.setIssued(false);
        return repo.save(book);
    }
}