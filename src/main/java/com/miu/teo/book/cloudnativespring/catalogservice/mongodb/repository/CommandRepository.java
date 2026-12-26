package com.miu.teo.book.cloudnativespring.catalogservice.mongodb.repository;

import com.miu.teo.book.cloudnativespring.catalogservice.mongodb.document.Command;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommandRepository extends MongoRepository<Command, String> {
    List<Command> findAllByStatus(String status);
}
