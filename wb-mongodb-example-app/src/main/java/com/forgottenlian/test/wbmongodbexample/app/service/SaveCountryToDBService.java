package com.forgottenlian.test.wbmongodbexample.app.service;

import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.forgottenlian.test.wbmongodbexample.app.model.CountryDocument;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.app.repository.CountriesRepository;

@Service
@Transactional
public class SaveCountryToDBService implements Consumer<WBCountryRecord> {

    private final CountriesRepository countriesRepository;

    public SaveCountryToDBService(CountriesRepository countriesRepository) {
        this.countriesRepository = countriesRepository;
    }

    @Override
    public void accept(WBCountryRecord wbCountryRecord) {
        CountryDocument countryDocument = null;

        Optional<CountryDocument> existingCountryOpt = countriesRepository
                .findByCountryCode(wbCountryRecord.countryCode());
        if (existingCountryOpt.isPresent()) {
            CountryDocument existingCountry = existingCountryOpt.get();
            countryDocument = new CountryDocument(existingCountry.id(), wbCountryRecord.countryCode(),
                    wbCountryRecord.countryName());
        } else {
            countryDocument = new CountryDocument(null, wbCountryRecord.countryCode(),
                    wbCountryRecord.countryName());
        }

        countriesRepository.save(countryDocument);
    }

}
