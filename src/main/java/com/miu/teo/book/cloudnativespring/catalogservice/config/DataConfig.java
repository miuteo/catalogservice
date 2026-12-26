package com.miu.teo.book.cloudnativespring.catalogservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableJdbcAuditing
@EnableMongoAuditing
@EnableJdbcRepositories(basePackages = "com.miu.teo.book.cloudnativespring.catalogservice.repository")
@EnableMongoRepositories(basePackages = "com.miu.teo.book.cloudnativespring.catalogservice.mongodb.repository")
public class DataConfig {
}
