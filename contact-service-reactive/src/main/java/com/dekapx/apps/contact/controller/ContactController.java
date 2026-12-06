package com.dekapx.apps.contact.controller;

import java.net.URI;

import com.dekapx.apps.contact.dto.ContactRequest;
import com.dekapx.apps.contact.dto.ContactResponse;
import com.dekapx.apps.contact.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService service;

    @PostMapping
    public Mono<ResponseEntity<ContactResponse>> create(@Valid @RequestBody ContactRequest request) {
        return service.create(request)
                .map(c -> ResponseEntity.created(URI.create("/api/v1/contacts/" + c.id())).body(c));
    }

    @GetMapping("/{id}")
    public Mono<ContactResponse> get(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public Flux<ContactResponse> list(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "50") int size) {
        return service.findAll(Math.max(page, 0), Math.min(Math.max(size, 1), 500));
    }

    @PutMapping("/{id}")
    public Mono<ContactResponse> update(@PathVariable Long id, @Valid @RequestBody ContactRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.delete(id).thenReturn(ResponseEntity.noContent().build());
    }
}
