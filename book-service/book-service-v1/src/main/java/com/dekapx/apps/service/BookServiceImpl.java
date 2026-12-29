package com.dekapx.apps.service;

import com.dekapx.apps.domain.Book;
import com.dekapx.apps.exception.BookNotFoundException;
import com.dekapx.apps.mapper.BookMapper;
import com.dekapx.apps.model.BookResponse;
import com.dekapx.apps.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static com.dekapx.apps.config.CacheNames.BOOKS;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    @Cacheable(cacheNames = BOOKS, key = "#id", sync = true)
    public BookResponse findById(Long id) {
        log.info("Perform look for book by id: [{}]", id);
        Optional<Book> bookOptional = this.bookRepository.findById(id);
        return bookOptional
                .map(this.bookMapper::toBookResponse)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    @Cacheable(cacheNames = BOOKS, key = "#isbn", sync = true)
    public BookResponse findByISBN(String isbn) {
        log.info("Perform look for book by ISBN: [{}]", isbn);
        Optional<Book> bookOptional = this.bookRepository.findByIsbn(isbn);
        return bookOptional
                .map(this.bookMapper::toBookResponse)
                .orElseThrow(() -> new BookNotFoundException(isbn));
    }
}
