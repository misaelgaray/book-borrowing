package com.digitalbooks.digitalbooks.dto;

import com.digitalbooks.digitalbooks.entity.BookEntity;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class BookDTO {
    String title;
    String author;
    String createdDate;
    String description;
    String id;
    Integer quantity;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public static BookDTO getBookDTO(BookEntity bookEntity) {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setId(bookEntity.getId());
        if (bookEntity.getAuthor() != null) {
            bookDTO.setAuthor(bookEntity.getAuthor().getName());
        }
        bookDTO.setDescription(bookEntity.getDescription());
        bookDTO.setTitle(bookEntity.getName());
        bookDTO.setQuantity(bookEntity.getQuantity());

        if (bookEntity.getCreatedDate() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            Instant instant = bookEntity.getCreatedDate().toInstant();
            ZoneId defaultZone = ZoneId.systemDefault();
            ZonedDateTime zonedDateTime = instant.atZone(defaultZone);
            String formattedDate =   formatter.format(zonedDateTime.toLocalDate());
            bookDTO.setCreatedDate(formattedDate);
        }

        return bookDTO;
    }
}
