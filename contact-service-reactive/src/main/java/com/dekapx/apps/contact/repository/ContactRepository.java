package com.dekapx.apps.contact.repository;

import com.dekapx.apps.contact.entity.Contact;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ContactRepository extends ReactiveCrudRepository<Contact, Long> {

    Flux<Contact> findAllBy(Pageable pageable);
}
