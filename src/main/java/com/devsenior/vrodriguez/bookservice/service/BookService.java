package com.devsenior.vrodriguez.bookservice.service;

import java.util.List;

import com.devsenior.vrodriguez.bookservice.model.Book;

public interface BookService {
    List<Book> findAll();
    Book findById(String id);
    Book create(Book info);
    Book update(String id, Book b);
    void delete(String id);
}
