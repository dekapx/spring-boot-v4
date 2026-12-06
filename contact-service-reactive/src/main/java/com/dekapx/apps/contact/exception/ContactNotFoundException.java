package com.dekapx.apps.contact.exception;

public class ContactNotFoundException extends RuntimeException {

    public ContactNotFoundException(Long id) {
        super("Contact not found with id " + id);
    }
}
