package com.forgottenlian.test.wbmongodbexample.app.it.controller;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.forgottenlian.test.wbmongodbexample.api.CountryRequest;
import com.forgottenlian.test.wbmongodbexample.api.CountryResponse;
import com.forgottenlian.test.wbmongodbexample.app.App;

@SpringBootTest(classes = App.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class GetCountryRestControllerIT {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void testGetCountryFromWB() {
        // given
        var request = new CountryRequest()
                .countryCode("AG")
                .refresh(true);

        // when
        var response = restTestClient.post()
                .uri("/country")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange();

        // then
        response.expectStatus().isOk()
                .expectBody(CountryResponse.class)
                .value(country -> {
                    assertThat(country.getCountryCode()).isEqualTo("AG");
                    assertThat(country.getCountryName()).isEqualTo("Antigua and Barbuda");
                });
    }

}
