package com.example.dxesk.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.dxesk.model.Book;
import com.example.dxesk.repository.dxeskrepository;
import com.example.dxesk.service.dxeskservice;


//  @Service marks a Java class that performs some service,
//  such as executing business logic, performing 
//  calculations, and calling external APIs.
@Service 
public class dxeskservice1 implements dxeskservice {
    @Autowired
    dxeskrepository dxeskRep;
    
    @Override
    public ArrayList<Book> findAllBooks() {
        return (ArrayList<Book>) dxeskRep.findAll();
    }
  
    @Override
    public Book findBookByID(String id) {
        Optional<Book> opt = dxeskRep.findById(id);
        if (opt.isPresent())
            return opt.get();
        else
            return null;
    }
  
    @Override
    public void addBook(Book book) {
        dxeskRep.save(book);
        List<Book> books=new ArrayList<>();
        books.add(new Book("bk101", "Gambardella, Matthew", "XML Developer's Guide", "Computer", 44.95, "2026-10-01", "An in-depth look at creating applications with XML."));
        books.add(new Book("bk102", "Ralls, Kim", "Midnight Rain", "Fantasy", 5.95, "2026-12-15", "A former architect battles corporate zombies."));
        for (Book b : books) {
            dxeskRep.save(b);
        }
    }

    @Override
    public void updateBook(Book book) {
        dxeskRep.save(book);
    }

    @Override
    public void deleteBook(String id) {
        dxeskRep.deleteById(id);
    }

    @Override
    public void deleteAllBooks() {
        dxeskRep.deleteAll();
    }
}

/* 
catalog": {
    "book": [
      {
        "id": "bk101",
        "author": "Gambardella, Matthew",
        "title": "XML Developer's Guide",
        "genre": "Computer",
        "price": 44.95,
        "publish_date": "2026-10-01",
        "description": "An in-depth look at creating applications with XML."
      },
      {
        "id": "bk102",
        "author": "Ralls, Kim",
        "title": "Midnight Rain",
        "genre": "Fantasy",
        "price": 5.95,
        "publish_date": "2026-12-15",
        "description": "A former architect battles corporate zombies."
*/