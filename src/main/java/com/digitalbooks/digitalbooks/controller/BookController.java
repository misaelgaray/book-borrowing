package com.digitalbooks.digitalbooks.controller;

import com.digitalbooks.digitalbooks.dto.BookDTO;
import com.digitalbooks.digitalbooks.dto.BorrowingDTO;
import com.digitalbooks.digitalbooks.entity.BookEntity;
import com.digitalbooks.digitalbooks.service.BookBorrowingService;
import com.digitalbooks.digitalbooks.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BookBorrowingService bookBorrowingService;

    public BookController(BookService bookService, BookBorrowingService bookBorrowingService) {
        this.bookService = bookService;
        this.bookBorrowingService = bookBorrowingService;
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookDTO> books = bookService.findAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(books);
    }

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO) {
        BookDTO createdBook = bookService.save(bookDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdBook);
    }

    @PostMapping(path = "/borrowed")
    public ResponseEntity<BorrowingDTO> borrowBook(@RequestBody BorrowingDTO borrowingDTO) throws Exception {
        BorrowingDTO borrowed = bookBorrowingService.borrowBook(borrowingDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(borrowed);
    }
}
