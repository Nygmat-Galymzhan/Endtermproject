package com.example.libraryfinall.patterns.factory;

import com.example.libraryfinall.model.Book;

public class BookFactory {

    public static Book createBook(String title, String author, String type, Double price) {

        String finalType = "UNKNOWN";

        if ("EBOOK".equalsIgnoreCase(type)) {
            finalType = "ELECTRONIC BOOK";
        } else if ("PRINTED".equalsIgnoreCase(type)) {
            finalType = "PRINTED BOOK";
        }


        return Book.builder()
                .title(title)
                .author(author)
                .price(price)
                .type(finalType)
                .build();
    }
}