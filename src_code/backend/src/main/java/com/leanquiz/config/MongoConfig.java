package com.leanquiz.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(
        basePackages = {
            "com.leanquiz.modules.lms.question",
        })
public class MongoConfig {}
