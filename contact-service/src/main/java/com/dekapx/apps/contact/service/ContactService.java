package com.dekapx.apps.contact.service;

import java.util.List;

import com.dekapx.apps.contact.config.CacheConfig;
import com.dekapx.apps.contact.dto.ContactRequest;
import com.dekapx.apps.contact.dto.ContactResponse;
import com.dekapx.apps.contact.entity.Contact;
import com.dekapx.apps.contact.exception.ContactNotFoundException;
import com.dekapx.apps.contact.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository repository;

    @Transactional
    @CachePut(cacheNames = CacheConfig.CONTACTS, key = "#result.id()")
    public ContactResponse create(ContactRequest request) {
        Contact contact = Contact.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .build();
        // saveAndFlush so a duplicate email fails here, before the cache is populated
        return ContactResponse.from(repository.saveAndFlush(contact));
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = CacheConfig.CONTACTS, key = "#id")
    public ContactResponse findById(Long id) {
        return repository.findById(id)
                .map(ContactResponse::from)
                .orElseThrow(() -> new ContactNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public List<ContactResponse> findAll(int page, int size) {
        return repository.findAllBy(PageRequest.of(page, size, Sort.by("id")))
                .map(ContactResponse::from)
                .getContent();
    }

    @Transactional
    @CachePut(cacheNames = CacheConfig.CONTACTS, key = "#id")
    public ContactResponse update(Long id, ContactRequest request) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new ContactNotFoundException(id));
        contact.setFirstName(request.firstName());
        contact.setLastName(request.lastName());
        contact.setEmail(request.email());
        contact.setPhoneNumber(request.phoneNumber());
        return ContactResponse.from(repository.saveAndFlush(contact));
    }

    @Transactional
    @CacheEvict(cacheNames = CacheConfig.CONTACTS, key = "#id")
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ContactNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
