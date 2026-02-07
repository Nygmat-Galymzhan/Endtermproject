package com.example.libraryfinall.controller;

import com.example.libraryfinall.model.Book;
import com.example.libraryfinall.patterns.factory.BookFactory;
import com.example.libraryfinall.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Book book = bookService.getBookById(id).orElseThrow();
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());
        return bookService.saveBook(book);
    }


    @PostMapping
    public Book createBook(@RequestBody Book bookRequest) {

        Book newBook = BookFactory.createBook(
                bookRequest.getTitle(),
                bookRequest.getAuthor(),
                bookRequest.getType(),
                bookRequest.getPrice()
        );

        return bookService.saveBook(newBook);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
}