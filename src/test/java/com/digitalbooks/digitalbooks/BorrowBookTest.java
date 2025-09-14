package com.digitalbooks.digitalbooks;

import com.digitalbooks.digitalbooks.controller.BookController;
import com.digitalbooks.digitalbooks.dto.BookDTO;
import com.digitalbooks.digitalbooks.dto.BorrowingDTO;
import com.digitalbooks.digitalbooks.exception.NotAvailableBooksException;
import com.digitalbooks.digitalbooks.service.BookBorrowingService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = BookController.class)
public class BorrowBookTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookBorrowingService bookBorrowingService;

    @Test
    public void shouldReturnNotFoundForBowwowing() throws Exception {

        BorrowingDTO borrowingDTO = new BorrowingDTO();
        borrowingDTO.setBorrowedAt("2025-11-25");
        borrowingDTO.setBorrowerName("Juanito");
        borrowingDTO.setBookId("asdasdasdasdasd");
        borrowingDTO.setBookName("Cien años de soledad");
        borrowingDTO.setQuantity(4);


        when(bookBorrowingService.borrowBook(borrowingDTO))
            .thenThrow(new NotAvailableBooksException("Not available books left"));

        mockMvc.perform(get("/books/borrowed"))
                .andExpect(status().isInternalServerError());
    }

}
