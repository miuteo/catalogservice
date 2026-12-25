package com.miu.teo.book.cloudnativespring.catalogservice.controller;

import com.miu.teo.book.cloudnativespring.catalogservice.domain.Book;
import com.miu.teo.book.cloudnativespring.catalogservice.dto.BookDto;
import com.miu.teo.book.cloudnativespring.catalogservice.mapper.BookMapper;
import com.miu.teo.book.cloudnativespring.catalogservice.service.BookService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("books")
@Slf4j
@AllArgsConstructor
public class BookController {
    private final BookService bookService;
    private final BookMapper bookMapper;

    @GetMapping
    public Iterable<BookDto> get(){
        log.info("Get all books");
        Iterable<BookDto> bookDtos = bookMapper.booksToBookDtos(bookService.viewBookList());
        log.info("Book list: {}", bookDtos);
        return bookDtos;
    }

    @GetMapping("{isbn}")
    public BookDto get(@PathVariable String isbn){
       return bookMapper.bookToBookDto(bookService.viewBookDetails(isbn));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto post(@Valid @RequestBody Book book){
        return bookMapper.bookToBookDto(bookService.addBookCatalog(book));
    }

    @DeleteMapping("{isbn}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String isbn){
        bookService.removeBookFromCatalog(isbn);
    }

    @PutMapping("{isbn}")
    public BookDto put(@PathVariable String isbn,@Valid @RequestBody Book book){
        return bookMapper.bookToBookDto(bookService.editBookDetails(isbn, book));
    }
}
