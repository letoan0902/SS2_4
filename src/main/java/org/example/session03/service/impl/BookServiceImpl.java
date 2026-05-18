package org.example.session03.service.impl;

import org.example.session03.model.entity.Book;
import org.example.session03.repository.BookRepository;
import org.example.session03.service.IBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service

public class BookServiceImpl implements IBookService {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public Book addBook(Book book) {

        return bookRepository.save(book);
    }

    @Override
    public ResponseEntity<?> updateBook(Book book) {
        Book oldBook =  getBookById(book.getId());
        if(oldBook == null){
            return new ResponseEntity<>("Không tìm thấy sách có id = " + book.getId(), HttpStatus.BAD_REQUEST);
        }
         return new ResponseEntity<>(bookRepository.save(book), HttpStatus.OK);
    }

    @Override
    public String deleteBookById(Long id) {
        Book oldBook =  getBookById(id);
        if(oldBook == null){
            return "Không tìm thấy sách với id = " + id ;
        }
        bookRepository.delete(oldBook);
        return "Xóa sách thành công";
    }

    @Override
    public List<Book> findAllBookAndSearchAuthor(String authorName) {
        return bookRepository.findAllBookAndSearchAuthor(authorName);
    }
}
