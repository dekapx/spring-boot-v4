package com.dekapx.apps.contact.dto;

import com.dekapx.apps.contact.entity.Contact;

public record ContactResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber) {

    public static ContactResponse from(Contact c) {
        return new ContactResponse(c.getId(), c.getFirstName(), c.getLastName(), c.getEmail(), c.getPhoneNumber());
    }
}
