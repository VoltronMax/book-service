package com.devsenior.vrodriguez.bookservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.vrodriguez.bookservice.model.Book;
import com.devsenior.vrodriguez.bookservice.service.BookService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/books")
public class BookController {

    
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAll(){
        return bookService.findAll();
    }
    
    @GetMapping("/{isbn}")
    public Book getBookByIsdn(@PathVariable String isbn){
        return bookService.findById(isbn);
    }

    @PostMapping
    public Book NewBook(@RequestBody Book b){
        return bookService.create(b);
    }

    @PutMapping("/{isbn}")
    public Book updateBook(@PathVariable @RequestBody String isbn, Book b){
        return bookService.update(isbn, b);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn){
        bookService.delete(isbn);

    }
    
}
