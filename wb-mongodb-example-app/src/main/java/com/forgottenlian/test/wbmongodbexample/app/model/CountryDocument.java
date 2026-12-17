package com.forgottenlian.test.wbmongodbexample.app.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("countries")
public record CountryDocument(
        @Id String id,
        @Indexed(unique = true) String countryCode,
        String countryName) {
}
