package com.dekapx.apps.mapper;

import com.dekapx.apps.domain.Book;
import com.dekapx.apps.model.BookRequest;
import com.dekapx.apps.model.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface BookMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Book toBook(BookRequest bookRequest);

    BookResponse toBookResponse(Book book);
}
