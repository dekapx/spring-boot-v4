package com.dekapx.apps.contact.mapper;

import com.dekapx.apps.contact.dto.ContactRequest;
import com.dekapx.apps.contact.dto.ContactResponse;
import com.dekapx.apps.contact.entity.Contact;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContactMapper {
    Contact toEntity(ContactRequest request);

    ContactResponse toResponse(Contact contact);
}
