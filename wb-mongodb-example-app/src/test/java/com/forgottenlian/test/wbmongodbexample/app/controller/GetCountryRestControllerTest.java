package com.forgottenlian.test.wbmongodbexample.app.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import com.forgottenlian.test.wbmongodbexample.app.configuration.ModelMapperConfig;
import com.forgottenlian.test.wbmongodbexample.app.exception.CountryNoFoundException;
import com.forgottenlian.test.wbmongodbexample.app.model.WBCountryRecord;
import com.forgottenlian.test.wbmongodbexample.app.service.GetCountryService;

@WebMvcTest(GetCountryRestController.class)
@Import(ModelMapperConfig.class)
class GetCountryRestControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    private GetCountryService mockGetCountryService;

    @Test
    void testSuccess() {
        // given
        var request = """
                {
                    "countryCode": "AG",
                    "refresh": false
                }
                """;
        when(mockGetCountryService.getCountry("AG", false))
                .thenReturn(new WBCountryRecord("AG", "Antigua and Barbuda"));

        // when
        var result = mvc.post().uri("/country")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request)
                .exchange();

        // then
        assertThat(result)
                .hasStatusOk()
                .bodyJson()
                .hasPathSatisfying("$.countryCode", path -> assertThat(path).isEqualTo("AG"))
                .hasPathSatisfying("$.countryName", path -> assertThat(path).isEqualTo("Antigua and Barbuda"));
    }

    @Test
    void testCountryNotFound() {
        // given
        var request = """
                {
                    "countryCode": "AG",
                    "refresh": false
                }
                """;
        when(mockGetCountryService.getCountry("AG", false))
                .thenThrow(new CountryNoFoundException("AG"));

        // when
        var result = mvc.post().uri("/country")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request)
                .exchange();

        // then
        assertThat(result)
                .hasStatus(HttpStatus.NOT_FOUND)
                .bodyJson()
                .extractingPath("$.errors[0]").isEqualTo("Country with code AG not found");
    }

    @Test
    void testInternalServerError() {
        // given
        var request = """
                {
                    "countryCode": "AG",
                    "refresh": true
                }
                """;
        when(mockGetCountryService.getCountry("AG", true))
                .thenThrow(new RuntimeException("Exception message"));

        // when
        var result = mvc.post().uri("/country")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request)
                .exchange();

        // then
        assertThat(result)
                .hasStatus(HttpStatus.INTERNAL_SERVER_ERROR)
                .bodyJson()
                .extractingPath("$.errors[0]").isEqualTo("Exception message");
    }

}
