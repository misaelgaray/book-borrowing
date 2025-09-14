package com.digitalbooks.digitalbooks.repository;

import com.digitalbooks.digitalbooks.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity, String> {

}
