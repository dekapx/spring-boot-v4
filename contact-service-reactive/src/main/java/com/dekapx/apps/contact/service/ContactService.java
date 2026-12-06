package com.dekapx.apps.contact.service;

import com.dekapx.apps.contact.dto.ContactRequest;
import com.dekapx.apps.contact.dto.ContactResponse;
import com.dekapx.apps.contact.entity.Contact;
import com.dekapx.apps.contact.exception.ContactNotFoundException;
import com.dekapx.apps.contact.mapper.ContactMapper;
import com.dekapx.apps.contact.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository repository;
    private final ContactMapper mapper;

    public Mono<ContactResponse> create(ContactRequest request) {
        Contact contact = getContact(request);
        return repository.save(contact).map(mapper::toResponse);
    }

    private static Contact getContact(ContactRequest request) {
        Contact contact = Contact.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .build();
        return contact;
    }

    public Mono<ContactResponse> findById(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ContactNotFoundException(id)))
                .map(mapper::toResponse);
    }

    public Flux<ContactResponse> findAll(int page, int size) {
        return repository.findAllBy(PageRequest.of(page, size, Sort.by("id")))
                .map(mapper::toResponse);
    }

    public Mono<ContactResponse> update(Long id, ContactRequest request) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ContactNotFoundException(id)))
                .map(existing -> getContact(request, existing))
                .flatMap(repository::save)
                .map(mapper::toResponse);
    }

    private static @NonNull Contact getContact(ContactRequest request, Contact existing) {
        existing.setFirstName(request.firstName());
        existing.setLastName(request.lastName());
        existing.setEmail(request.email());
        existing.setPhoneNumber(request.phoneNumber());
        return existing;
    }

    public Mono<Void> delete(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new ContactNotFoundException(id)))
                .flatMap(repository::delete);
    }
}
