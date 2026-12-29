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
                    assertThat(b.getTitle()).isEqualTo("Modern Java in Action");
                    assertThat(b.getAuthor()).isEqualTo("Raoul-Gabriel Urma");
                    assertThat(b.getIsbn()).isEqualTo("9781617293566");
                    assertThat(b.getPublishedDate()).isEqualTo(LocalDate.of(2018, 11, 15));
                    assertThat(b.getAvailableCopies()).isEqualTo(5);
                });
    }

    private Book createBook() {
        return Book.builder()
                .title("Modern Java in Action")
                .author("Raoul-Gabriel Urma")
                .isbn("9781617293566")
                .publishedDate(LocalDate.of(2018, 11, 15))
                .availableCopies(5)
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }
}
