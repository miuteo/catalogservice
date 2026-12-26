package com.miu.teo.book.cloudnativespring.catalogservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;

@Configuration
@EnableJdbcAuditing
@EnableJdbcRepositories(basePackages = "com.miu.teo.book.cloudnativespring.catalogservice.repository")
public class SqlConfig {
}

