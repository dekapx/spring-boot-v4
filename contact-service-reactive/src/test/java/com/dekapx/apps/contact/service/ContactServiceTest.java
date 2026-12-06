package com.dekapx.apps.contact.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.dekapx.apps.contact.dto.ContactResponse;
import com.dekapx.apps.contact.dto.ContactRequest;
import com.dekapx.apps.contact.entity.Contact;
import com.dekapx.apps.contact.exception.ContactNotFoundException;
import com.dekapx.apps.contact.mapper.ContactMapper;
import com.dekapx.apps.contact.repository.ContactRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    ContactRepository repository;

    @Mock
    ContactMapper mapper;

    @InjectMocks
    ContactService service;

    private final ContactRequest request =
            new ContactRequest("Jane", "Doe", "jane@example.com", "+353 1 234 5678");

    private final ContactResponse response =
            new ContactResponse(1L, "Jane", "Doe", "jane@example.com", "+353 1 234 5678");
    private final Contact contact =
            Contact.builder().id(1L).firstName("Jane").lastName("Doe")
                    .email("jane@example.com").phoneNumber("+353 1 234 5678").build();

    @Test
    void createReturnsSavedContact() {
        when(mapper.toResponse(any(Contact.class)))
                .thenReturn(response);
        when(repository.save(any(Contact.class)))
                .thenReturn(Mono.just(contact));

        StepVerifier.create(service.create(request))
                .expectNextMatches(r -> r.id() == 1L && r.email().equals("jane@example.com"))
                .verifyComplete();
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(service.findById(99L))
                .expectError(ContactNotFoundException.class)
                .verify();
    }
}
