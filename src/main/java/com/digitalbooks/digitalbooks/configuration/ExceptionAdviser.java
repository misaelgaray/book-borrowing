package com.digitalbooks.digitalbooks.configuration;

import com.digitalbooks.digitalbooks.dto.ErrorResponse;
import com.digitalbooks.digitalbooks.exception.BookNotFoundException;
import com.digitalbooks.digitalbooks.exception.NotAvailableBooksException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionAdviser {

    @ExceptionHandler(NotAvailableBooksException.class)
    public ResponseEntity<ErrorResponse> handleNotAvailableBook(NotAvailableBooksException notAvailableBooksException) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(
                        notAvailableBooksException.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value()
                ));
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException bookNotFoundException) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(
                        bookNotFoundException.getMessage(),
                        HttpStatus.NOT_FOUND.value()
                ));
    }
}
