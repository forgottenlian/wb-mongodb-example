package com.forgottenlian.test.wbmongodbexample.app.http;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import com.forgottenlian.test.wbmongodbexample.worldbank_xml_api.Countries;

@HttpExchange("/country")
public interface WBCountryClient {

    @GetExchange("/{countryCode}")
    Countries getCountry(@PathVariable("countryCode") String countryCode);
}
