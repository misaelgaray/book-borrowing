package com.digitalbooks.digitalbooks.dto;

import com.digitalbooks.digitalbooks.entity.BookBorrowingEntity;
import com.digitalbooks.digitalbooks.utils.DateUtils;

public class BorrowingDTO {
    String bookId;
    String bookName;
    String borrowerName;
    String borrowedAt;
    String returnedAt;
    Integer quantity;

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public String getBorrowedAt() {
        return borrowedAt;
    }

    public void setBorrowedAt(String borrowedAt) {
        this.borrowedAt = borrowedAt;
    }

    public String getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(String returnedAt) {
        this.returnedAt = returnedAt;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public static BorrowingDTO getBorrowingDTO(BookBorrowingEntity bookBorrowingEntity) {
        BorrowingDTO borrowingDTO =  new BorrowingDTO();
        borrowingDTO.setBorrowerName(bookBorrowingEntity.getBorrowerName());
        borrowingDTO.setQuantity(bookBorrowingEntity.getQuantity());
        if (bookBorrowingEntity.getBook() != null) {
            borrowingDTO.setBookId(bookBorrowingEntity.getBook().getId());
            borrowingDTO.setBookName(bookBorrowingEntity.getBook().getName());
        }
        if (bookBorrowingEntity.getBorrowDate() != null) {
            borrowingDTO.setBorrowedAt(DateUtils.getFormattedDate(bookBorrowingEntity.getBorrowDate()));
        }
        if (bookBorrowingEntity.getReturnDate() != null) {
            borrowingDTO.setReturnedAt(DateUtils.getFormattedDate(bookBorrowingEntity.getReturnDate()));
        }
        return borrowingDTO;
    }
}
