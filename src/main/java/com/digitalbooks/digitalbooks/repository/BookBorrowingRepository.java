package com.digitalbooks.digitalbooks.repository;

import com.digitalbooks.digitalbooks.entity.BookBorrowingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookBorrowingRepository extends JpaRepository<BookBorrowingEntity, String> {
}
