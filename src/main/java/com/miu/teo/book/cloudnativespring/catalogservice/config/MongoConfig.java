package com.miu.teo.book.cloudnativespring.catalogservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoAuditing
@EnableMongoRepositories(basePackages = "com.miu.teo.book.cloudnativespring.catalogservice.mongodb.repository")
public class MongoConfig {
}
