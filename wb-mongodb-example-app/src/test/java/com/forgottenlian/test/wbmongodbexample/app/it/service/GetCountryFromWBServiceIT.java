package com.forgottenlian.test.wbmongodbexample.app.it.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.forgottenlian.test.wbmongodbexample.app.service.GetCountryFromWBService;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class GetCountryFromWBServiceIT {

    @Autowired
    private GetCountryFromWBService getCountryFromWBService;

    @Test
    void testGetCountryFromWBService_success() {
        // when
        var result = getCountryFromWBService.apply("AG");

        // then
        assertThat(result).isNotNull();
        assertThat(result.countryCode()).isEqualTo("AG");
        assertThat(result.countryName()).isEqualTo("Antigua and Barbuda");
    }
    
}
