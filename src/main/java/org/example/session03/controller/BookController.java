package org.example.session03.controller;

import lombok.RequiredArgsConstructor;
import org.example.session03.model.entity.Book;
import org.example.session03.service.IBookService;
import org.example.session03.service.impl.BookServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final IBookService bookService;
    @GetMapping
    public ResponseEntity<List<Book>> getBooks(@RequestParam(name = "search", defaultValue = "")String search){
        return ResponseEntity.ok(bookService.findAllBookAndSearchAuthor(search));
    }

    @PostMapping("/add")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@RequestBody Book book, @PathVariable Long id){
        return bookService.updateBook(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBookById(@PathVariable long id){
        return new ResponseEntity<>(bookService.deleteBookById(id),HttpStatus.OK);
    }
}
