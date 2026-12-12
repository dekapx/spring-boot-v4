package com.dekapx.apps.contact.repository;

import com.dekapx.apps.contact.entity.Contact;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    // Slice avoids the extra COUNT(*) query that Page would run on every list call.
    Slice<Contact> findAllBy(Pageable pageable);
}
