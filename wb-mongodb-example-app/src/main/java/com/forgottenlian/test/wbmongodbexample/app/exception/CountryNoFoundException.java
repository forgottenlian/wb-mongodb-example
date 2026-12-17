package com.forgottenlian.test.wbmongodbexample.app.exception;

public class CountryNoFoundException extends RuntimeException {

    private final String countryCode;

    public CountryNoFoundException(String countryCode) {
        super("Country with code %s not found".formatted(countryCode));
        this.countryCode = countryCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

}
