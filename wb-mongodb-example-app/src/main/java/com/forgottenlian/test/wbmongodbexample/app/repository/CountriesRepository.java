package com.forgottenlian.test.wbmongodbexample.app.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.forgottenlian.test.wbmongodbexample.app.model.CountryDocument;

@Repository
public interface CountriesRepository extends MongoRepository<CountryDocument, String> {

    Optional<CountryDocument> findByCountryCode(String countryCode);
}
