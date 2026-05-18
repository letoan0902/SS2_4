package org.example.session03.repository;

import org.example.session03.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {
    @Query("select b from Book b where b.author like %:search%")
    List<Book> findAllBookAndSearchAuthor(@Param("search") String search);
}
