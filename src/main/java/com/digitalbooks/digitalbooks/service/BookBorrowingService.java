package com.digitalbooks.digitalbooks.service;

import com.digitalbooks.digitalbooks.annotation.LoggerExecutor;
import com.digitalbooks.digitalbooks.dto.BorrowingDTO;
import com.digitalbooks.digitalbooks.entity.BookBorrowingEntity;
import com.digitalbooks.digitalbooks.entity.BookEntity;
import com.digitalbooks.digitalbooks.exception.BookNotFoundException;
import com.digitalbooks.digitalbooks.exception.NotAvailableBooksException;
import com.digitalbooks.digitalbooks.repository.BookBorrowingRepository;
import com.digitalbooks.digitalbooks.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BookBorrowingService {
    private static BookBorrowingRepository bookBorrowingRepository;
    private static BookRepository bookRepository;

    public BookBorrowingService(
            BookBorrowingRepository bookBorrowingRepository,
            BookRepository bookRepository
    ) {
        this.bookBorrowingRepository = bookBorrowingRepository;
        this.bookRepository = bookRepository;
    }

    public List<BorrowingDTO> getBookBorrowings() {
        return bookBorrowingRepository.findAll()
                .stream()
                .map(BorrowingDTO::getBorrowingDTO)
                .toList();
    }

    @LoggerExecutor
    @Transactional(
        rollbackOn = {
            BookNotFoundException.class,
            NotAvailableBooksException.class
        })
    public BorrowingDTO borrowBook(
            BorrowingDTO borrowingDTO
    ) throws BookNotFoundException, NotAvailableBooksException {
        BookEntity bookEntity = bookRepository.findById(borrowingDTO.getBookId()).orElse(null);
        if (bookEntity == null) {
            throw new BookNotFoundException("The book with id: " + borrowingDTO.getBookId() + " does not exists");
        }

        if (bookEntity.getQuantity() < borrowingDTO.getQuantity()) {
            throw new NotAvailableBooksException("There is not available books for your request");
        }

        bookEntity.setQuantity(bookEntity.getQuantity() - borrowingDTO.getQuantity());
        bookRepository.save(bookEntity);

        BookBorrowingEntity bookBorrowingEntity = new BookBorrowingEntity();
        bookBorrowingEntity.setBook(bookEntity);
        bookBorrowingEntity.setBorrowerName(borrowingDTO.getBorrowerName());
        bookBorrowingEntity.setBorrowDate(new Date());
        bookBorrowingEntity.setQuantity(borrowingDTO.getQuantity());
        bookBorrowingEntity.setCreatedDate(new Date());
        bookBorrowingRepository.save(bookBorrowingEntity);
        return BorrowingDTO.getBorrowingDTO(bookBorrowingEntity);
    }
}
