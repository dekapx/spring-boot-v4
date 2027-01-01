package com.dekapx.apps.service;

import com.dekapx.apps.domain.Book;
import com.dekapx.apps.exception.ResourceNotFoundException;
import com.dekapx.apps.mapper.BookMapper;
import com.dekapx.apps.model.BookResponse;
import com.dekapx.apps.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookServiceImplTest {
    private static final String TITLE = "Sample Book";
    private static final String AUTHOR = "John Doe";
    private static final String ISBN = "978-3-16-148410-0";

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    public void givenValidBookId_shouldReturnBookResponse() {
        when(this.bookRepository.findById(1L)).thenReturn(Optional.of(new Book()));
        when(this.bookMapper.toBookResponse(any(Book.class))).thenReturn(createBookResponse());

        BookResponse bookResponse = this.bookService.findById(1L);
        assertThat(bookResponse)
                .isNotNull()
                .satisfies(response -> {
                    assertThat(bookResponse.getId()).isEqualTo(1L);
                    assertThat(bookResponse.getIsbn()).isEqualTo(ISBN);
                    assertThat(bookResponse.getTitle()).isEqualTo(TITLE);
                    assertThat(bookResponse.getAuthor()).isEqualTo(AUTHOR);
                });
        verify(this.bookRepository, times(1)).findById(1L);
        verify(this.bookMapper, times(1)).toBookResponse(any(Book.class));
    }

    @Test
    public void givenInvalidBookId_shouldThrowResourceNotFoundException() {
        when(this.bookRepository.findById(1L)).thenReturn(Optional.empty());
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> this.bookService.findById(1L)
        );
        assertThat(exception).hasMessage("Book with id 1 not found");
        verify(this.bookRepository, times(1)).findById(1L);
    }

    private BookResponse createBookResponse() {
        return BookResponse.builder()
                .id(1L)
                .isbn(ISBN)
                .title(TITLE)
                .author(AUTHOR)
                .build();
    }
}
