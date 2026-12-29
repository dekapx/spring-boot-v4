package com.dekapx.apps.service;

import com.dekapx.apps.model.BookResponse;

public interface BookService {
    BookResponse findById(Long id);

    BookResponse findByISBN(String isbn);
}
