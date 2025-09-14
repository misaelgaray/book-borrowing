package com.digitalbooks.digitalbooks.service;

import com.digitalbooks.digitalbooks.dto.BookDTO;
import com.digitalbooks.digitalbooks.entity.AuthorEntity;
import com.digitalbooks.digitalbooks.entity.BookEntity;
import com.digitalbooks.digitalbooks.repository.AuthorRepository;
import com.digitalbooks.digitalbooks.repository.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<BookDTO> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(BookDTO::getBookDTO)
                .toList();
    }

    @Transactional
    public BookDTO save(BookDTO bookDTO) {
        BookEntity bookEntity = new BookEntity();
        bookEntity.setDescription(bookDTO.getDescription());
        bookEntity.setName(bookDTO.getTitle());
        bookEntity.setQuantity(bookDTO.getQuantity());
        bookEntity.setCreatedDate(new Date());

        List<AuthorEntity> authorEntities = authorRepository.findByName(bookDTO.getAuthor());
        AuthorEntity authorEntity;
        if (authorEntities != null && !authorEntities.isEmpty()) {
            authorEntity = authorEntities.get(0);
        } else {
            authorEntity = new AuthorEntity();
            authorEntity.setName(bookDTO.getAuthor());
            authorEntity.setCreatedDate(new Date());
            authorRepository.save(authorEntity);
        }

        bookEntity.setAuthor(authorEntity);

        bookRepository.save(bookEntity);
        return BookDTO.getBookDTO(bookEntity);
    }

}
