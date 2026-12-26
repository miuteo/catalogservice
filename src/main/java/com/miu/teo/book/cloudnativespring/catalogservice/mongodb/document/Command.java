package com.miu.teo.book.cloudnativespring.catalogservice.mongodb.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Document
public record Command(
        @Id String id,
        String type,
        Map<String, Object> payload,
        @CreatedDate
        Instant createdAt,
        String status
) {
}
