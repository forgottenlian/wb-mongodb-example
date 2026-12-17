package com.forgottenlian.test.wbmongodbexample.app.controller;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.forgottenlian.test.wbmongodbexample.api.CountryRequest;
import com.forgottenlian.test.wbmongodbexample.api.CountryResponse;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.app.service.GetCountryService;

@RestController
@RequestMapping("/")
public class GetCountryRestController {

    private static final Logger log = LoggerFactory.getLogger(GetCountryRestController.class);

    private final GetCountryService getCountryService;
    private final ModelMapper modelMapper;

    public GetCountryRestController(GetCountryService getCountryService, ModelMapper modelMapper) {
        this.getCountryService = getCountryService;
        this.modelMapper = modelMapper;
    }

    @PostMapping(path = "/country", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CountryResponse> requestCountry(@RequestBody CountryRequest request) {
        log.debug("Received country request: {}", request);

        WBCountryRecord wbCountryRecord = getCountryService.getCountry(request.getCountryCode(),
                request.getRefresh());
        CountryResponse response = modelMapper.map(wbCountryRecord, CountryResponse.class);

        return ResponseEntity.ok(response);
    }

}
