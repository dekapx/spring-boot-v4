package com.dekapx.apps.repository;

import com.dekapx.apps.domain.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book, Long> {
}
