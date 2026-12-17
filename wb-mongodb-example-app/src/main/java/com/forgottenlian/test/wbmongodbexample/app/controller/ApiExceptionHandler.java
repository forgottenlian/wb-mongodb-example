package com.forgottenlian.test.wbmongodbexample.app.controller;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.forgottenlian.test.wbmongodbexample.api.CountryResponse;
import com.forgottenlian.test.wbmongodbexample.app.exception.CountryNoFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ExceptionHandler(CountryNoFoundException.class)
    public ResponseEntity<CountryResponse> handleCountryNotFound(CountryNoFoundException ex) {
        log.warn("Country not found: {}", ex.getCountryCode());

        CountryResponse response = new CountryResponse()
                .addErrorsItem(ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CountryResponse> handleUnexpected(Exception ex) {
        log.error("Failed to process country request", ex);

        CountryResponse response = new CountryResponse()
                .addErrorsItem(Objects.requireNonNullElse(ex.getMessage(), "Unexpected error"));

        return ResponseEntity.internalServerError().body(response);
    }
}
