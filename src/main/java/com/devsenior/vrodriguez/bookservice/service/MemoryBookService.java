package com.devsenior.vrodriguez.bookservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.vrodriguez.bookservice.model.Book;

@Service
public class MemoryBookService implements BookService {

    private List<Book>books = new ArrayList<>();

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(String id) {
        return books.stream()
        .filter(b -> b.getIsbn().equals(id))
        .peek(System.out::println)
        .findFirst()
        .orElse(null);
    }

    @Override
    public Book create(Book info) {
        books.add(info);
        return info;
        }

    @Override
    public Book update(String id, Book b) {
        var book = findById(id);
        if(book!=null){
            book.setIsbn(b.getIsbn());
            book.setTitle(b.getTitle());
            book.setTitle(b.getTitle());
        }
        return book;

    }

    @Override
    public void delete(String id) {
        books = books.stream()
        .filter(b -> !b.getIsbn().equalsIgnoreCase(id))
        .toList();
        //var book = findById(id);
        //books.remove(book);
    }
    
}
