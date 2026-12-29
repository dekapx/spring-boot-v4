package com.dekapx.apps.controller;

import com.dekapx.apps.model.BookResponse;
import com.dekapx.apps.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Books", description = "Manage the book catalog")
@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
@Tag(name = "Books", description = "CRUD operations on books")
public class BookController {
    private final BookService bookService;

    @Operation(summary = "Find book by id")
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> findById(
            @Parameter(description = "Book id", example = "101")
            @PathVariable Long id) {
        BookResponse bookResponse = this.bookService.findById(id);
        return ResponseEntity.ok(bookResponse);
    }

    @Operation(summary = "Find book by ISBN")
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookResponse> findByISBN(
            @Parameter(description = "Book ISBN", example = "978-0-123456-78-9")
            @PathVariable String isbn) {
        BookResponse bookResponse = this.bookService.findByISBN(isbn);
        return ResponseEntity.ok(bookResponse);
    }
}
