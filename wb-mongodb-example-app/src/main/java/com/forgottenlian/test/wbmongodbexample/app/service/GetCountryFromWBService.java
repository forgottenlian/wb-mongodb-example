package com.forgottenlian.test.wbmongodbexample.app.service;

import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.forgottenlian.test.wbmongodbexample.app.exception.CountryNoFoundException;
import com.forgottenlian.test.wbmongodbexample.app.http.WBCountryClient;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.worldbank_xml_api.Countries;
import com.forgottenlian.test.wbmongodbexample.worldbank_xml_api.CountryType;

@Service
public class GetCountryFromWBService implements Function<String, WBCountryRecord> {

    private static final Logger log = LoggerFactory.getLogger(GetCountryFromWBService.class);
    private final WBCountryClient wbCountryClient;

    public GetCountryFromWBService(WBCountryClient wbCountryClient) {
        this.wbCountryClient = wbCountryClient;
    }

    @Override
    public WBCountryRecord apply(String countryCode) {

        Countries countries = wbCountryClient.getCountry(countryCode);
        log.debug("Received country data from World Bank API: {}", countries);

        CountryType countryType = countries.getCountry().stream()
                .findFirst()
                .orElseThrow(() -> new CountryNoFoundException(countryCode));

        return new WBCountryRecord(countryType.getIso2Code(), countryType.getName());
    }

}
