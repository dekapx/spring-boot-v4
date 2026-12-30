package com.dekapx.apps.service;

import com.dekapx.apps.model.BookRequest;
import com.dekapx.apps.model.BookResponse;
import jakarta.validation.Valid;

public interface BookService {
    BookResponse findById(Long id);

    BookResponse findByISBN(String isbn);

    BookResponse create(@Valid BookRequest bookRequest);
}
