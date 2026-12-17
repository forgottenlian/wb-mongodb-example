package com.forgottenlian.test.wbmongodbexample.app.it.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.AutoConfigureDataMongo;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import com.forgottenlian.test.wbmongodbexample.app.model.CountryDocument;
import com.forgottenlian.test.wbmongodbexample.app.repository.CountriesRepository;

@DataMongoTest
@AutoConfigureDataMongo
class CountriesRepositoryIT {

    @Autowired
    private CountriesRepository countriesRepository;

    @BeforeEach
    void setUp() {
        countriesRepository.deleteAll();
    }

    @Test
    void shouldFindByCountryCode() {
        // given
        CountryDocument country = new CountryDocument(null, "AG", "Antigua and Barbuda");
        countriesRepository.save(country);

        // when
        Optional<CountryDocument> found = countriesRepository.findByCountryCode("AG");

        // then
        assertThat(found).isPresent();
        assertThat(found.get().countryCode()).isEqualTo("AG");
        assertThat(found.get().countryName()).isEqualTo("Antigua and Barbuda");
    }

    @Test
    void shouldReturnEmptyWhenCountryCodeNotExists() {
        Optional<CountryDocument> found = countriesRepository.findByCountryCode("XX");
        assertThat(found).isEmpty();
    }
}
