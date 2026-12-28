package com.dekapx.apps.mapper;

import com.dekapx.apps.domain.Book;
import com.dekapx.apps.model.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface BookMapper {
    BookResponse toBookResponse(Book book);
}
