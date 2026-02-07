package com.example.libraryfinall.service;

import com.example.libraryfinall.model.Book;
import com.example.libraryfinall.repository.BookRepository;
import com.example.libraryfinall.patterns.singleton.LibraryLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {


    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book saveBook(Book book) {

        LibraryLogger.getInstance().info("Adding a new book: " + book.getTitle());
        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {

        LibraryLogger.getInstance().info("Erasing book, ID: " + id);
        bookRepository.deleteById(id);
    }


    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
}