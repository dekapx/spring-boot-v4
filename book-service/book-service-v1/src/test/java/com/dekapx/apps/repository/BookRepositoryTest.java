package com.dekapx.apps.repository;

import com.dekapx.apps.domain.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.Instant;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {
    private static final String TITLE = "Modern Java in Action";
    private static final String AUTHOR = "Raoul-Gabriel Urma";
    private static final String ISBN = "9781617293566";

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    public void setup() {
        this.bookRepository.save(createBook());
    }

    @AfterEach
    public void tearDown() {
        this.bookRepository.deleteAll();
    }

    @Test
    public void shouldFindBookByIsbn() {
        Book retrievedBook = this.bookRepository
                .findByIsbn("9781617293566")
                .orElse(null);

        assertThat(retrievedBook)
                .isNotNull()
                .satisfies(b -> {
                    assertThat(b.getId()).isEqualTo(1L);
                    assertThat(b.getTitle()).isEqualTo(TITLE);
                    assertThat(b.getAuthor()).isEqualTo(AUTHOR);
                    assertThat(b.getIsbn()).isEqualTo(ISBN);
                    assertThat(b.getPublishedDate()).isEqualTo(LocalDate.of(2018, 11, 15));
                    assertThat(b.getAvailableCopies()).isEqualTo(5);
                });
    }

    private Book createBook() {
        return Book.builder()
                .title(TITLE)
                .author(AUTHOR)
                .isbn(ISBN)
                .publishedDate(LocalDate.of(2018, 11, 15))
                .availableCopies(5)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }
}
