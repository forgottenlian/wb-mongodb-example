package com.forgottenlian.test.wbmongodbexample.app.service;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.forgottenlian.test.wbmongodbexample.app.exception.CountryNoFoundException;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;

@Service
public class GetCountryService {

    private static final Logger log = LoggerFactory.getLogger(GetCountryService.class);

    private final Function<String, WBCountryRecord> getCountryFromWBService;
    private final Function<String, WBCountryRecord> getCountryFromDBService;
    private final Consumer<WBCountryRecord> saveCountryToDBService;

    public GetCountryService(Function<String, WBCountryRecord> getCountryFromWBService,
            Function<String, WBCountryRecord> getCountryFromDBService,
            Consumer<WBCountryRecord> saveCountryToDBService) {
        this.getCountryFromWBService = getCountryFromWBService;
        this.getCountryFromDBService = getCountryFromDBService;
        this.saveCountryToDBService = saveCountryToDBService;
    }

    public WBCountryRecord getCountry(String countryCode, boolean refresh) {
        log.debug("Getting country for: '{}' refresh: {}", countryCode, refresh);

        if (refresh) {
            log.debug("Refreshing country data for: {}", countryCode);

            WBCountryRecord wbCountryRecord = getCountryFromWBService.apply(countryCode);
            saveCountryToDBService.accept(wbCountryRecord);
        }

        return Optional.ofNullable(getCountryFromDBService.apply(countryCode))
                .orElseThrow(() -> new CountryNoFoundException(countryCode));
    }

}
