package com.miu.teo.book.cloudnativespring.catalogservice.controller;

import com.miu.teo.book.cloudnativespring.catalogservice.mongodb.document.Command;
import com.miu.teo.book.cloudnativespring.catalogservice.service.CommandService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/commands")
@AllArgsConstructor
@Slf4j
public class CommandController {

    private final CommandService commandService;

    @GetMapping
    public Iterable<Command> getAllCommands() {
        log.info("Get all commands");
        return commandService.getAllCommands();
    }
}
