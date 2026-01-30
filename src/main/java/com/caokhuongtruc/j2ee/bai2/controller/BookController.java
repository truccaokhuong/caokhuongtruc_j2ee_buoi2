package com.caokhuongtruc.j2ee.bai2.controller;

import com.caokhuongtruc.j2ee.bai2.model.Book;
import com.caokhuongtruc.j2ee.bai2.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id){
        return bookService.getBookById(id);
    }

    @PostMapping
    public String addBook(@RequestBody Book book){
        bookService.addBook(book);
        return "Book add successfully";
    }

    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book updateBook){
        bookService.updateBook(id, updateBook);
        return "Book update successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id){
        bookService.deleteBook(id);
        return "Book delete successfully";
    }
}
