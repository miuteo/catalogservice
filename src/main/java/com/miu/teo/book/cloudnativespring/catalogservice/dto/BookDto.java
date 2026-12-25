package com.miu.teo.book.cloudnativespring.catalogservice.dto;

import lombok.Data;

@Data
public class BookDto {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private Double price;
    private String publisher;
}
