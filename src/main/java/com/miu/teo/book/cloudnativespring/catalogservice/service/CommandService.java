package com.miu.teo.book.cloudnativespring.catalogservice.service;

import com.miu.teo.book.cloudnativespring.catalogservice.mongodb.document.Command;
import com.miu.teo.book.cloudnativespring.catalogservice.mongodb.repository.CommandRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CommandService {
    private final CommandRepository commandRepository;

    public Iterable<Command> getAllCommands() {
        return commandRepository.findAll();
    }
}
