package com.example.dxesk.controller;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.dxesk.model.Book;
import com.example.dxesk.service.dxeskservice1;

@CrossOrigin(origins = "http://localhost:5173") // Allow requests from the frontend running on localhost:5173
@RequestMapping("/api") // Base URL for all endpoints in this controller

@RestController
public class dxeskController {
  
    @Autowired
    dxeskservice1 dxserv1;

    @PostMapping("/books")
    public void add(@RequestBody Book book) {
        dxserv1.addBook(book);
    }

    @PutMapping("books/{id}")
    public void updateBook(@PathVariable String id, @RequestBody Book book) {
        book.setId(id); // Ensure the book's ID is set to the path variable
        dxserv1.updateBook(book);
    }

    @GetMapping("/findall")
    public ArrayList<Book> getAllBooks() {
        return dxserv1.findAllBooks();
    }

    @GetMapping("/findbyid/{id}")
    public Book getBookUsingId(@PathVariable String id) {
        return dxserv1.findBookByID(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        dxserv1.deleteBook(id);
    }
}