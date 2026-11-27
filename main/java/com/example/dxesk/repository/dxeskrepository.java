package com.example.dxesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.example.dxesk.model.Book;

// @Repository is a Spring annotation that
// indicates that the decorated class is a repository.
@Repository 
public interface dxeskrepository extends JpaRepository<Book, String> {
}
