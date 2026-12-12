package com.dekapx.apps.contact.dto;

import com.dekapx.apps.contact.entity.Contact;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ContactResponse", description = "A stored contact")
public record ContactResponse(
        @Schema(example = "101") Long id,
        @Schema(example = "Jane") String firstName,
        @Schema(example = "Doe") String lastName,
        @Schema(example = "jane.doe@example.com") String email,
        @Schema(example = "+353 1 234 5678") String phoneNumber) {

    public static ContactResponse from(Contact c) {
        return new ContactResponse(c.getId(), c.getFirstName(), c.getLastName(), c.getEmail(), c.getPhoneNumber());
    }
}
