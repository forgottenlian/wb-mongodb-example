package com.forgottenlian.test.wbmongodbexample.app.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

import com.forgottenlian.test.wbmongodbexample.app.http.WBCountryClient;

@Configuration
@ImportHttpServices(group = "wb-service", types = { WBCountryClient.class })
public class HttpClientConfig {

    @Bean
    public RestClientHttpServiceGroupConfigurer wbClientGroupConfigurer(@Value("${wb.api.url}") String baseUrl) {
        return groups -> groups.filterByName("wb-service")
                .forEachClient((group, builder) -> builder.baseUrl(baseUrl));
    }

}
