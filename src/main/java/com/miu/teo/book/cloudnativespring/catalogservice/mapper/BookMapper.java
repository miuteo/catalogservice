package com.miu.teo.book.cloudnativespring.catalogservice.mapper;

import com.miu.teo.book.cloudnativespring.catalogservice.domain.Book;
import com.miu.teo.book.cloudnativespring.catalogservice.dto.BookDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BookMapper {

    BookDto bookToBookDto(Book book);

    Iterable<BookDto> booksToBookDtos(Iterable<Book> books);
}
