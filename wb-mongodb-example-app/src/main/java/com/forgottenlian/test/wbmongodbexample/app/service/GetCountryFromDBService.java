package com.forgottenlian.test.wbmongodbexample.app.service;

import java.util.function.Function;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.app.repository.CountriesRepository;

@Service
public class GetCountryFromDBService implements Function<String, WBCountryRecord> {

    private final CountriesRepository countriesRepository;
    private final ModelMapper modelMapper;

    public GetCountryFromDBService(CountriesRepository countriesRepository, ModelMapper modelMapper) {
        this.countriesRepository = countriesRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public WBCountryRecord apply(String countryCode) {
        return countriesRepository.findByCountryCode(countryCode)
                .map(country -> modelMapper.map(country, WBCountryRecord.class))
                .orElse(null);
    }

}
