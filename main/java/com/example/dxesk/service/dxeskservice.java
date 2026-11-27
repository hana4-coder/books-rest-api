package com.example.dxesk.service;

import java.util.ArrayList;
import com.example.dxesk.model.Book;
public interface dxeskservice {
    ArrayList<Book> findAllBooks();
    Book findBookByID(String id);
    void addBook(Book book);
    void updateBook(Book book);
    void deleteBook(String id);
    void deleteAllBooks();
}